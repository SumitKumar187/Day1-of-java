package com.sboot.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sboot.dto.UpdateUserRequest;
import com.sboot.service.UserService;
import com.sboot.wrapper.UserWrapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserService userService;
	
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody Map<String,String> requestMap){
		try {
			return userService.register(requestMap);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return ResponseEntity.internalServerError().body("Something went wrong");
	}

	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Map<String, String> requestMap){
		try {
			return userService.login(requestMap);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return ResponseEntity.internalServerError().body("Something went wrong");
	}
	
	@GetMapping("/get")
	public ResponseEntity<List<UserWrapper>> getAllUser(){
		try {
			return userService.getAllUser();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(), HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@PostMapping("/update")
    public ResponseEntity<String> updateUser(@RequestBody UpdateUserRequest request) {
        try {
            return userService.updateUser(request);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Something went wrong");
        }
    }
	
	 @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteUser(@PathVariable String id) {
	        userService.deleteUser(id);
	        return ResponseEntity.ok("User deleted successfully");
	    }
	    
	
	@GetMapping("/checkToken")
	public ResponseEntity<String> checkToken(){
		try {
			return userService.checkToken();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return ResponseEntity.internalServerError().body("Something went wrong");
	}
	
	@PostMapping("/changePassword")
		public ResponseEntity<String> changePassword(@RequestBody Map<String,String> requestMap,HttpServletRequest request){
			try {
				return userService.changePassword(requestMap,request);
			}catch(Exception ex) {
				ex.printStackTrace();
			}
			return ResponseEntity.internalServerError().body("Something went wrong");
	}
	
	@PostMapping("/forgotPassword")
	public ResponseEntity<String> forgotPassword(@RequestBody Map<String,String> requestMap){
		try {
			return userService.forgotPassword(requestMap);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return ResponseEntity.internalServerError().body("Something went wrong");
	}
	
	@PostMapping("/verify-otp")
	public ResponseEntity<String> verifyOtp(@RequestBody Map<String, String> requestMap) {
	    return userService.verifyOtp(requestMap);
	}
	
	
	
	
}
