package com.sboot.service;

import java.util.*;

import org.springframework.beans.factory.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.*;
import com.google.common.base.Strings;
import com.sboot.Dao.CategoryDao;
import com.sboot.entity.Category;

import jakarta.transaction.*;

@Service
public class CategoryService {

	@Autowired
	CategoryDao categoryDao;
	
	@Transactional
	public ResponseEntity<String> addNewCategory(Map<String, String> requestMap) {
		try {
			System.out.println("Incoming map: " + requestMap); 
			if(validateCategoryMap(requestMap,false)) {
				categoryDao.save(getCategoryFromMap(requestMap, false));
				return ResponseEntity.ok("Category added successfully");
			}else {
                return ResponseEntity.badRequest().body("Invalid category data");
			}
		}catch(Exception ex) {
			ex.printStackTrace();
			return ResponseEntity.internalServerError().body("Something went wrong");
		}	
	}
	

	
//...........	
		
		public ResponseEntity<List<Category>> getAllCategory(String filterValue) {
			try {
				System.out.println("Categories Fetched");
				if(!Strings.isNullOrEmpty(filterValue) && filterValue.equalsIgnoreCase("true")) {
					return new ResponseEntity<List<Category>>(categoryDao.getAllCategory(),HttpStatus.OK);
				}
				return new ResponseEntity<>(categoryDao.findAll(),HttpStatus.OK);
			}catch(Exception ex) {
				ex.printStackTrace();
				
			}
			return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
		
//...........
		
		public ResponseEntity<String> updateCategory(Map<String, String> requestMap) {
			try {
				System.out.println("RequestMap: "+requestMap);
				if(validateCategoryMap(requestMap,true)) {
					Optional optional = categoryDao.findById(Integer.parseInt(requestMap.get("categoryId")));
					if(!optional.isEmpty()) {
						categoryDao.save(getCategoryFromMap(requestMap,true));
						return ResponseEntity.status(HttpStatus.OK).body("Category Updated Successfully");
					}else {
						return ResponseEntity.status(HttpStatus.OK).body("Category ID not found");
					}
				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid data");
			}catch(Exception ex) {
				ex.printStackTrace();	
			}
			return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
		}
	
//...............Validation Method....................
		
		private boolean validateCategoryMap(Map<String, String> requestMap, boolean validateId) {
			if(requestMap.containsKey("categoryName")) {
				if(requestMap.containsKey("categoryId") && validateId) {
					return true;
				}else if(!validateId){
					return true;
				}
			}
			return false;
		}
		
		private Category getCategoryFromMap(Map<String,String> requestMap, Boolean isAdd) {
			Category category =new Category();
			if(isAdd) {
				category.setCategoryId(Integer.parseInt(requestMap.get("categoryId")));
			}
			category.setCategoryName(requestMap.get("categoryName"));
			return category;
		}

	

}
