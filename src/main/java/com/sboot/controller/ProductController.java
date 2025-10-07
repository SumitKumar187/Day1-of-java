package com.sboot.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sboot.service.ProductService;
import com.sboot.wrapper.ProductWrapper;

@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	ProductService productService;
	
//....to add products.....	
	
	@PostMapping("/add")
	public ResponseEntity<String> addNewProduct(@RequestBody Map<String,String> requestMap){
		try {
			return productService.addNewProduct(requestMap);
		}catch(Exception ex) {
			ex.printStackTrace();	
			}
		return ResponseEntity.internalServerError().body("Internal Server Error");
	}

//....to get products.....	
	
	@GetMapping("/get")
	public ResponseEntity<List<ProductWrapper>> getAllProduct(){
		try {
			return productService.getAllProduct();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return null;
	}
	
//....to update products.....
	
	@PostMapping("/update")
	public ResponseEntity<String> updateProduct(@RequestBody Map<String,String> requestMap){
		try {
			return productService.updateProduct(requestMap);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return null;
	}
	
//....to delete products.....
	
	@PostMapping("/delete/{productId}")
	public ResponseEntity<String> deleteProduct(@PathVariable Integer productId){
		try {
			return productService.deleteProduct(productId);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return ResponseEntity.internalServerError().body("Internal Server Error");
		
	}
	
//....to update product status.....	
	
	@PostMapping("/updateStatus")
	public ResponseEntity<String> updateStatus(@RequestBody Map<String,String> requestMap){
		try {
			return productService.updateStatus(requestMap);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return ResponseEntity.internalServerError().body("Internal Server Error");
	}

//....to get product by category.....		
	
	@GetMapping("/getByCategory/{categoryId}")
	public ResponseEntity<List<ProductWrapper>> getByCategory(@PathVariable Integer categoryId){
		try {
			return productService.getByCategory(categoryId);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return null;
	}
	
//....to get product by id.....	
	
	@GetMapping("/getById/{productId}")
	public ResponseEntity<List<ProductWrapper>> getProductById(@PathVariable Integer productId){
		try {
			return productService.getProductById(productId);
		}catch(Exception ex) {
			ex.printStackTrace();		}
		return null;
	}
	
}
