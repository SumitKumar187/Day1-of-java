//package com.sboot.JWT;
//
//import java.io.IOException;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import io.jsonwebtoken.Claims;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@Component
//public class JwtFilter extends OncePerRequestFilter{
//
//	@Autowired
//	private JwtUtil jwtUtil;
//	
//	@Autowired
//	private CustomerUsersDetailsService service;
//	
//	Claims claims = null;
//	private String userName = null;
//	
//	
//	@Override
//	protected void doFilterInternal(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, FilterChain filterChain)
//			throws ServletException, IOException {
//		if(httpServletRequest.getServletPath().equals("/user/login")) {
//			filterChain.doFilter(httpServletRequest, httpServletResponse);
//		}else {
//			String authorizationHeader = httpServletRequest.getHeader("Authorization");
//			String token = null;
//			String userName=null;
//			
//			if(authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
//				token = authorizationHeader.substring(7);
////				try{userName = jwtUtil.extractUserName(token);}
////				catch(Exception ex) { return;}
////				}
//				claims = jwtUtil.extractAllClaims(token);
//				if(claims!=null)
//					 userName = claims.getSubject();
//					httpServletRequest.setAttribute("claims", claims);
//			}
//			
//			if(userName != null && SecurityContextHolder.getContext().getAuthentication()==null) {
//				UserDetails userDetails = service.loadUserByUsername(userName);
//				if(jwtUtil.ValidateToken(token, userDetails)) {
//					UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = 
//							new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
//					usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(httpServletRequest));
//					SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
//				}
//			}
//			filterChain.doFilter(httpServletRequest, httpServletResponse);
//		}		
//}
//
//	public boolean isAdmin() {
//		return "admin".equalsIgnoreCase((String) claims.get("role"));
//	}
//	
//	
//	public boolean isUser() {
//		return "user".equalsIgnoreCase((String) claims.get("role"));
//	}
//	
////	public boolean isAdmin(HttpServletRequest request) {
////	    Claims claims = (Claims) request.getAttribute("claims");
////	    return claims != null && "admin".equalsIgnoreCase((String) claims.get("role"));
////	}
////
////	public boolean isUser(HttpServletRequest request) {
////	    Claims claims = (Claims) request.getAttribute("claims");
////	    return claims != null && "user".equalsIgnoreCase((String) claims.get("role"));
////	}
//	
//	public String getCurrentUser() {
//		return userName;
//	}
//	
//}


package com.sboot.JWT;

import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.sboot.Dao.UserDao;
import com.sboot.entity.User;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private CustomerUsersDetailsService service;
    
    @Autowired
    UserDao userDao;

//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
//            throws ServletException, IOException {
//
//        if (request.getServletPath().equals("/user/login")) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        String authorizationHeader = request.getHeader("Authorization");
//        String token = null;
//        String userName = null;
//
//        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
//            token = authorizationHeader.substring(7);
//
//            try {
//                Claims claims = jwtUtil.extractAllClaims(token);
//                if (claims != null) {
//                    userName = claims.getSubject();
//                    request.setAttribute("claims", claims); // per-request scope
//                }
//            } catch (Exception e) {
//                // Token invalid or expired — just continue with filterChain
//            }
//        }
//
//        if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//            UserDetails userDetails = service.loadUserByUsername(userName);
//            if (jwtUtil.ValidateToken(token, userDetails)) {
//                UsernamePasswordAuthenticationToken authToken =
//                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//                SecurityContextHolder.getContext().setAuthentication(authToken);
//            }
//        }
//
//        filterChain.doFilter(request, response);
//    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        if (request.getServletPath().equals("/user/login")) {
            filterChain.doFilter(request, response);
            return;
        }

        String authorizationHeader = request.getHeader("Authorization");
        String token = null;
        String userName = null;

        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            token = authorizationHeader.substring(7);
            try {
               Claims claims = jwtUtil.extractAllClaims(token); // Save claims to field if you use it elsewhere
                if (claims != null) {
                    userName = claims.getSubject();
                    request.setAttribute("claims", claims); // Optional: store per-request
                }
            } catch (Exception e) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid or expired token.");
                return;
            }
        }

        if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            User user = userDao.findByUserEmail(userName);
            if (user == null) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("User not found.");
                return;
            }

            // Check session expiry
            if (user.getSessionExpiresAt() != null && user.getSessionExpiresAt().isBefore(LocalDateTime.now())) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Session expired. Please login again.");
                return;
            }

            // Check account lockout
            if (user.getAccountLockedAt() != null && user.getAccountLockedAt().isAfter(LocalDateTime.now().minusMinutes(15))) {
                response.setStatus(423);
                response.getWriter().write("Account is locked. Try again later.");
                return;
            }

            // Token & user valid, proceed
            UserDetails userDetails = service.loadUserByUsername(userName);
            if (jwtUtil.ValidateToken(token, userDetails)) {
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);
    }
 

    // Updated to get from request scope (thread-safe)
    public String getCurrentUser(HttpServletRequest request) {
        Claims claims = (Claims) request.getAttribute("claims");
        return claims != null ? claims.getSubject() : null;
    }

    public boolean isAdmin(HttpServletRequest request) {
        Claims claims = (Claims) request.getAttribute("claims");
        return claims != null && "admin".equalsIgnoreCase((String) claims.get("role"));
    }

    public boolean isUser(HttpServletRequest request) {
        Claims claims = (Claims) request.getAttribute("claims");
        return claims != null && "user".equalsIgnoreCase((String) claims.get("role"));
    }
    
 
}
