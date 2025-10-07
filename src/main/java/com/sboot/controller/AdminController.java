package com.sboot.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sboot.Dao.UserDao;
import com.sboot.entity.User;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	UserDao userDao;
	
	@PutMapping("/lock/{userId}")
	public ResponseEntity<String> lockUser(@PathVariable String userId) {
	    User user = userDao.findById(userId).orElse(null);
	    if (user == null)
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");

	    user.setAccountLockedAt(LocalDateTime.now());
	    userDao.save(user);
	    return ResponseEntity.ok("User locked successfully");
	}

	@PutMapping("/unlock/{userId}")
	public ResponseEntity<String> unlockUser(@PathVariable String userId) {
	    User user = userDao.findById(userId).orElse(null);
	    if (user == null)
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");

	    user.setAccountLockedAt(null);
	    user.setFailedLoginAttempts(0);
	    userDao.save(user);
	    return ResponseEntity.ok("User unlocked successfully");
	}

	
	
}
