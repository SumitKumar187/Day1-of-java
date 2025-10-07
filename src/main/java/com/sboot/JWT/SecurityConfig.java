package com.sboot.JWT;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	  @Autowired
	    private JwtFilter jwtFilter;
	
	
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        return http
//            .csrf(AbstractHttpConfigurer::disable)
//            .authorizeHttpRequests(auth -> auth
//            		.requestMatchers("/setup/init","/user/get","user/changePassword","/user/login","/user/update","/user/**").permitAll()
//                .requestMatchers("/admin/lock/**","/admin/unlock/**","/product/**","/category/**","/order/**","/customer/**").permitAll()
//                .requestMatchers("/suppliers/**","/supplier/**","/bill/**","/api/payments/**").permitAll()
//                .requestMatchers("/admin/**").hasRole("ADMIN")
//                .requestMatchers("/inventory/**").hasRole("INVENTORY_MANAGER")
//                .requestMatchers("/user/**","/user/get").hasAnyRole("USER", "ADMIN")
//                .anyRequest().authenticated()
//            )
//            .exceptionHandling(ex -> ex
//                .authenticationEntryPoint((request, response, authException) ->
//                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized")
//                )
//            )
////            .httpBasic(Customizer.withDefaults())
//            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//            .build();
//    }
//    // Register JwtFilter
//    @Bean
//    public SecurityFilterChain addJwtFilter(HttpSecurity http) throws Exception {
//        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
//        return http.build();
//    }

	  @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        http
	            .csrf(csrf -> csrf.disable())
	            .authorizeHttpRequests(auth -> auth
	                // Public endpoints
	                .requestMatchers(
	                        "/setup/init",
	                        "/user/login",
	                        "/user/register",   // example if you have signup
	                        "/user/forgot-password"
	                ).permitAll()

	                // Role-based endpoints
	                .requestMatchers("/admin/**").hasRole("ADMIN")
	                .requestMatchers("/inventory/**").hasRole("INVENTORY_MANAGER")
	                .requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")

	                // Everything else must be authenticated
	                .anyRequest().authenticated()
	            )
	            .exceptionHandling(ex -> ex
	                .authenticationEntryPoint((request, response, authException) ->
	                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized")
	                )
	            )
	            // Stateless (no sessions, only JWT)
	            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

	        // Register JwtFilter BEFORE UsernamePasswordAuthenticationFilter
	        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

	        return http.build();
	    }

	  

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
