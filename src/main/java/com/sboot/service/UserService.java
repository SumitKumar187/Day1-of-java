package com.sboot.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.google.common.base.Strings;
import com.sboot.Dao.RoleDao;
import com.sboot.Dao.UserDao;
import com.sboot.JWT.CustomerUsersDetailsService;
import com.sboot.JWT.JwtFilter;
import com.sboot.JWT.JwtUtil;
import com.sboot.dto.UpdateUserRequest;
import com.sboot.entity.Role;
import com.sboot.entity.User;
import com.sboot.utils.EmailUtil;
import com.sboot.utils.OtpStorage;
import com.sboot.utils.OtpUtil;
import com.sboot.wrapper.UserWrapper;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class UserService {

	
	@Autowired
	UserDao userDao;
	 
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	CustomerUsersDetailsService customerUsersDetailsService;
	
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	JwtFilter jwtFilter;
	
	@Autowired
	EmailUtil emailUtil;
	
	@Autowired 
	RoleDao roleDao;
	
	@Autowired
	OtpUtil otpUtil;
	
	@Autowired 
	OtpStorage otpStorage;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

//...............................................
	
	private boolean isValidEmail(String email) {
	    return email != null && email.contains("@") && email.endsWith(".com");
	}

	private boolean isValidPassword(String password) {
	    String pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
	    return password != null && password.matches(pattern);
	}
	
//............................................	
	
//	public ResponseEntity<String> register(Map<String, String> requestMap) {
//		try {
//			if(validateSignUpMap(requestMap)) {
//				
//
//				User user = userDao.findByUserEmail(requestMap.get("userEmail"));
//				if(Objects.isNull(user)) {
//					userDao.save(getUserFromMap(requestMap));
//					return ResponseEntity.ok().body("User Register Successfully");
//				}
//				else {
//					return ResponseEntity.badRequest().body("Email already Exist");
//				}	
//			}
//			else {
//				return ResponseEntity.badRequest().body("Invalid Data");
//			}
//		}catch(Exception ex) {
//			ex.printStackTrace();
//		}
//		return ResponseEntity.internalServerError().body("Something went wrong");
//	}
	
	public ResponseEntity<String> register(Map<String, String> requestMap) {
	    try {
	        if (validateSignUpMap(requestMap)) {
	            String email = requestMap.get("userEmail");

	            // Email validation
	            if (!isValidEmail(email)) {
	                return ResponseEntity.badRequest().body("Invalid email. Must contain '@' and end with '.com'");
	            }

	            User user = userDao.findByUserEmail(email);
	            if (Objects.isNull(user)) {
	                // Generate system password
	                String generatedPassword = generateSecurePassword();

	                // Encrypt password and set in map before user creation
	                requestMap.put("userPassword", generatedPassword);
	                userDao.save(getUserFromMap(requestMap));

	                // Send password to email
	                emailUtil.sendSimpleMessage(email,
	                        "Account Created - Login Credentials",
	                        "Your account has been created successfully.\n\nYour system-generated password is: "
	                                + generatedPassword + "\n\nPlease change your password after first login.");

	                return ResponseEntity.ok().body("User Registered Successfully. Password sent to your email.");
	            } else {
	                return ResponseEntity.badRequest().body("Email already exists");
	            }
	        } else {
	            return ResponseEntity.badRequest().body("Invalid Data");
	        }
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	    return ResponseEntity.internalServerError().body("Something went wrong");
	}
	
	
//..........................
	
	private String generateSecurePassword() {
	    String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	    String lower = "abcdefghijklmnopqrstuvwxyz";
	    String digits = "0123456789";
	    String symbols = "@$!%*?&";
	    String allChars = upper + lower + digits + symbols;
	    SecureRandom random = new SecureRandom();

	    StringBuilder password = new StringBuilder();

	    // Ensure at least one of each requirement
	    password.append(upper.charAt(random.nextInt(upper.length())));
	    password.append(lower.charAt(random.nextInt(lower.length())));
	    password.append(digits.charAt(random.nextInt(digits.length())));
	    password.append(symbols.charAt(random.nextInt(symbols.length())));

	    // Fill remaining characters
	    for (int i = 4; i < 10; i++) {
	        password.append(allChars.charAt(random.nextInt(allChars.length())));
	    }

	    // Shuffle the characters for randomness
	    List<Character> chars = password.chars()
	            .mapToObj(c -> (char) c)
	            .collect(Collectors.toList());
	    Collections.shuffle(chars);
	    StringBuilder finalPassword = new StringBuilder();
	    chars.forEach(finalPassword::append);

	    return finalPassword.toString();
	}


	
//..............................................
	
	private boolean validateSignUpMap(Map<String, String> requestMap) {
		if(requestMap.containsKey("userName") && requestMap.containsKey("userMobile")
				&& requestMap.containsKey("userEmail") && requestMap.containsKey("userPassword")) {
			return true;
		}
		return false;
	}
	
	private User getUserFromMap(Map<String, String> requestMap) {
		User user = new User();
//		Role role = roleDao.findByRoleName(requestMap.get("userRole"))
//                .orElseThrow(() -> new RuntimeException("Role not found"));
//		user.setUserRole(role);
		 String roleName = requestMap.get("userRole");
		    Role role = roleDao.findByRoleName(roleName)
		            .orElseThrow(() -> new RuntimeException("Role not found"));

		    user.setUserRole(role); 
		String generatedUserId = generateCustomUserId(user);
        user.setUserId(generatedUserId);
		user.setUserName(requestMap.get("userName"));
		user.setUserMobile(requestMap.get("userMobile"));
		user.setUserEmail(requestMap.get("userEmail"));
		user.setUserPassword(passwordEncoder.encode(requestMap.get("userPassword")));
		
		user.setUserStatus("true");
		
		return user;
	}
	
	private String generateCustomUserId(User user) {
	    // 1. Get role prefix
	    String rolePrefix = switch (user.getUserRole().getRoleName()) {
	        case "PROCUREMENT_OFFICER" -> "PO";
	        case "INVENTORY_MANAGER" -> "IM";
	        case "ADMIN" -> "AD";
	        case "PRODUCTION_MANAGER" -> "PM";
	        case "PRODUCTION_SCHEDULER" -> "PS";
	        case "SUPPLIER" -> "SUPP";
	        default -> "XX";
	    };
	    int randomNumber = new Random().nextInt(9000) + 1000;
	    return rolePrefix+randomNumber;
	}

//...................................................

//	public ResponseEntity<String> login(Map<String, String> requestMap) {
//		try {
//			System.out.println("Login Working");
//			System.out.println("Email:"+requestMap.get("userEmail"));
//			System.out.println("Password:"+requestMap.get("userPassword"));
//			Authentication auth = authenticationManager.authenticate(
//					new UsernamePasswordAuthenticationToken(requestMap.get("userEmail"), requestMap.get("userPassword"))
//					);
//			//debuging.............
//			System.out.println("Authentication successful? " + auth.isAuthenticated());
//				
//			
//			if (auth.isAuthenticated()) {
//	            UserDetails userDetails = customerUsersDetailsService.loadUserByUsername(requestMap.get("userEmail"));
//	            Role role = customerUsersDetailsService.getUserDetail().getUserRole();
//	            String token = jwtUtil.generateToken(userDetails.getUsername(), role);
//	            //debuging..............
//	            System.out.println("Generated Token: " + token);
//	            return new ResponseEntity<String>("{\"token\":\"" + token + "\"}", HttpStatus.OK);
//	        }
//			
//		}catch(Exception ex) {
//			ex.printStackTrace();
//		}
//		return new ResponseEntity<String>("Bad Credentials",HttpStatus.BAD_REQUEST);
//	}
	
	public ResponseEntity<?> login(Map<String, String> loginRequest) {
	    String email = loginRequest.get("userEmail");
	    String password = loginRequest.get("userPassword");

	    User user = userDao.findByUserEmail(email);
	    System.out.println("Login email: " + email);

	    if (user == null)
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");

	    // If account is locked
	    if (user.getAccountLockedAt() != null && user.getAccountLockedAt().isAfter(LocalDateTime.now().minusMinutes(15))) {
	        return ResponseEntity.status(HttpStatus.LOCKED).body("Account locked. Try again later.");
	    }

	    // Validate password
	    if (!passwordEncoder.matches(password, user.getUserPassword())) {
	        int attempts = user.getFailedLoginAttempts() + 1;
	        user.setFailedLoginAttempts(attempts);

	        // Lock account after 3 failed attempts
	        if (attempts >= 3) {
	            user.setAccountLockedAt(LocalDateTime.now());
	        }

	        userDao.save(user);
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	    }

	    // Successful login
	    user.setFailedLoginAttempts(0);
	    user.setAccountLockedAt(null);
	    user.setLastLoginAt(LocalDateTime.now());
	    user.setSessionExpiresAt(LocalDateTime.now().plusMinutes(30)); // or any session timeout
	    userDao.save(user);

	    String token = jwtUtil.generateToken(user.getUserEmail(), user.getUserRole().getRoleName());

	    return ResponseEntity.ok(Collections.singletonMap("token", token));
	}


//..............................

	public ResponseEntity<List<UserWrapper>> getAllUser() {
		try {
		
				return new ResponseEntity<>(userDao.getAllUser(),HttpStatus.OK);
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.INTERNAL_SERVER_ERROR);
	}

//......................................

//	public ResponseEntity<String> update(Map<String, String> requestMap) {
//		try {
//
//				Optional<User> optional = userDao.findById((requestMap.get("userId")));
//				if(!optional.isEmpty()) {
//					userDao.updateStatus(requestMap.get("userStatus"),(requestMap.get("userId")),(requestMap.get("userRole")));
//			//		sendMailToAllAdmin(requestMap.get("userStatus"), optional.get().getUserEmail(),userDao.getAllAdmin());
//					return ResponseEntity.ok().body("User updated Successfully");
//				}else {
//					return ResponseEntity.ok().body("User id does not exist");
//				}
//
//		}catch(Exception ex) {
//			ex.printStackTrace();
//		}
//		return ResponseEntity.internalServerError().body("Something went wrong");
//	}
	
//	public ResponseEntity<String> updateUser(UpdateUserRequest requestMap) {
//	    try {
//	        Optional<User> optional = userDao.findById(requestMap.getUserId());
//
//	        if (optional.isPresent()) {
//	            User user = optional.get();
//
//	            // Do NOT update userId
//	            user.setUserName(requestMap.getUserName());
//	            user.setUserEmail(requestMap.getUserEmail());
//	            user.setUserPassword(passwordEncoder.encode(requestMap.get("userPassword")));
//	            user.setUserStatus(requestMap.getUserStatus());
//	            user.setUserRole(requestMap.getUserRole());
//
//	            userDao.save(user);  // Will update the record since ID is the same
//
//	            return ResponseEntity.ok("User updated successfully");
//	        } else {
//	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
//	        }
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
//	    }
//	}
	public ResponseEntity<String> updateUser(UpdateUserRequest request) {
        try {
            Optional<User> optional = userDao.findById(request.getUserId());

            if (optional.isPresent()) {
                User user = optional.get();

                user.setUserName(request.getUserName());
                user.setUserEmail(request.getUserEmail());
                user.setUserStatus(request.getUserStatus());

                // Get role from DB
                Role role = roleDao.findByRoleName(request.getRoleName())
                        .orElseThrow(() -> new RuntimeException("Role not found"));
                user.setUserRole(role);

                userDao.save(user);

                return ResponseEntity.ok("User updated successfully");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Something went wrong");
        }
    }


//.............................

//	private void sendMailToAllAdmin(String userStatus, String user, List<String> allAdmin) {
//		allAdmin.remove(jwtFilter.getCurrentUser());
//		if(userStatus != null && userStatus.equalsIgnoreCase("true")) {
//			emailUtil.sendSimpleMessage(jwtFilter.getCurrentUser(),"Account Approved","User:- "+ user +"\n is approved by \nAdmin:- "+jwtFilter.getCurrentUser(),allAdmin);
//		}else {
//			emailUtil.sendSimpleMessage(jwtFilter.getCurrentUser(),"Account Disabled","User:- "+user+"\n is disabled by \nAdmin:- "+jwtFilter.getCurrentUser(),allAdmin);
//		}
//	}

//...............................
	
	 public void deleteUser(String id) {
	        if (!userDao.existsById(id)) {
	            throw new RuntimeException("User not found with ID: " + id);
	        }
	        userDao.deleteById(id);
	    }
	 
	
//..............................

	public ResponseEntity<String> checkToken() {
		return ResponseEntity.ok().body("true");
	}


//..............................
	
//	public ResponseEntity<String> changePassword(Map<String, String> requestMap) {
//		try {
//			User userObj = userDao.findByUserEmail(jwtFilter.getCurrentUser());
//			if(userObj !=null) {
//				if(userObj.getUserPassword().equals(requestMap.get("oldPassword"))) {
//					userObj.setUserPassword(requestMap.get("newPassword"));
//					userDao.save(userObj);
//					return ResponseEntity.ok().body("Password Updated Successfully");
//				}
//				return ResponseEntity.badRequest().body("Incorrect Old Password");
//			}
//			return ResponseEntity.internalServerError().body("Something went wrong");
//		}catch(Exception ex) {
//			ex.printStackTrace();
//		}
//		return ResponseEntity.internalServerError().body("Something went wrong");
//	}
//	public ResponseEntity<String> changePassword(Map<String, String> requestMap,HttpServletRequest request) {
//	    try {
//	        User userObj = userDao.findByUserEmail(jwtFilter.getCurrentUser(request));
//
//	        if (userObj != null) {
//	            String oldPassword = requestMap.get("oldPassword");
//	            String newPassword = requestMap.get("newPassword");
//
//	            // Use passwordEncoder to match
//	            if (passwordEncoder.matches(oldPassword, userObj.getUserPassword())) {
//	                userObj.setUserPassword(passwordEncoder.encode(newPassword));
//	                userDao.save(userObj);
//	                return ResponseEntity.ok("Password Updated Successfully");
//	            }
//
//	            return ResponseEntity.badRequest().body("Incorrect Old Password");
//	        }
//
//	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
//
//	    } catch (Exception ex) {
//	        ex.printStackTrace();
//	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
//	    }
//	}

	
	public ResponseEntity<String> changePassword(Map<String, String> requestMap, HttpServletRequest request) {
	    try {
	        String email = jwtFilter.getCurrentUser(request);  // Extract user email from JWT
	        User user = userDao.findByUserEmail(email);

	        if (user == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
	        }

	        String oldPassword = requestMap.get("oldPassword");
	        String newPassword = requestMap.get("newPassword");
	        System.out.println("DB Password: " + user.getUserPassword());
	        System.out.println("Input Old Password: " + oldPassword);
	        System.out.println("Matches: " + passwordEncoder.matches(oldPassword, user.getUserPassword()));


	        if (!passwordEncoder.matches(oldPassword, user.getUserPassword())) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Incorrect old password");
	        }

	        if (passwordEncoder.matches(newPassword, user.getUserPassword())) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("New password must be different from old password");
	        }
	        
//	        if (passwordEncoder.matches(newPassword, user.getUserPassword())) {
//	            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("New password must be different from old password");
//	        }

	        if (!isValidPassword(newPassword)) {
	            return ResponseEntity.badRequest().body(
	                "Password must be at least 8 characters, include 1 uppercase, 1 lowercase, 1 number, and 1 symbol"
	            );
	        }

	        user.setUserPassword(passwordEncoder.encode(newPassword));
	        userDao.save(user);

	        return ResponseEntity.ok("Password changed successfully");

	    } catch (Exception ex) {
	        ex.printStackTrace();
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
	    }
	}


//...............................

//	public ResponseEntity<String> forgotPassword(Map<String, String> requestMap) {
//		try {
//			User user =  userDao.findByUserEmail(requestMap.get("userEmail"));
//			if(!Objects.isNull(user) && !Strings.isNullOrEmpty(user.getUserEmail()))
//				emailUtil.forgetMail(user.getUserEmail(), "Credentials for Login", user.getUserPassword());
//			return ResponseEntity.ok().body("Check your email for credentials");
//		}catch(Exception ex) {
//			ex.printStackTrace();
//		}
//		return ResponseEntity.internalServerError().body("Something went wrong");
//	}
	
	
	public ResponseEntity<String> forgotPassword(Map<String, String> requestMap) {
	    try {
	        String email = requestMap.get("userEmail");

	        User user = userDao.findByUserEmail(email);
	        if (user == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
	        }

	        String otp = otpUtil.generateOtp();
	        otpStorage.storeOtp(email, otp);

	        String subject = "Reset Password OTP";
	        String message = "Your OTP for resetting password is: " + otp + "\nThis OTP is valid for 5 minutes.";

	        emailUtil.forgetMail(email, subject, message);

	        return ResponseEntity.ok("OTP sent to your email");
	    } catch (Exception ex) {
	        ex.printStackTrace();
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error sending OTP");
	    }
	}
	
	
	public ResponseEntity<String> verifyOtp(Map<String, String> requestMap) {
	    String email = requestMap.get("userEmail");
	    String otp = requestMap.get("otp");

	    if (email == null || otp == null) {
	        return ResponseEntity.badRequest().body("Missing required fields");
	    }

	    if (otpStorage.isValidOtp(email, otp)) {
	        return ResponseEntity.ok("OTP verified successfully");
	    } else {
	        return ResponseEntity.badRequest().body("Invalid or expired OTP");
	    }
	}

	

}
