package com.sboot.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sboot.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

	
	@Autowired
	DashboardService dashboardService;
	
	@GetMapping("/details")
	public ResponseEntity<Map<String, Object>> getCount(){
		try {
			return dashboardService.getCount();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return null;
	}
	
}
