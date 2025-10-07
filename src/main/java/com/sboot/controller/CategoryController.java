package com.sboot.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.sboot.entity.Category;
import com.sboot.service.CategoryService;

@RestController
@RequestMapping("/category")
public class CategoryController {

	@Autowired
	CategoryService categoryService;
	
	
//....Add Category.......
	
	@PostMapping("/add")
	public ResponseEntity<String> addNewCategory(@RequestBody Map<String,String> requestMap){
		try {
			return categoryService.addNewCategory(requestMap);
		}catch(Exception ex) {
			ex.printStackTrace();
			return ResponseEntity.internalServerError().body("Internal Server Error");
		}
		
	}
	
//....Get All Category.......
	
	@GetMapping("/get")
	public ResponseEntity<List<Category>> getAllCategory(String filterValue){
		try {
			return categoryService.getAllCategory(filterValue);
		}catch(Exception ex) {
			ex.printStackTrace();
			return null;
		}
	}
	
//....Update Category.......
	
	@PostMapping("/update")
	public ResponseEntity<String> updateCategory(@RequestBody Map<String,String> requestMap){
		try {
			return categoryService.updateCategory(requestMap);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return ResponseEntity.internalServerError().body("Internal Server Error");

	}
	
}
