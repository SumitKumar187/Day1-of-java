package com.sboot.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sboot.Dao.ProductDao;
import com.sboot.entity.Category;
import com.sboot.entity.Product;
import com.sboot.wrapper.ProductWrapper;

@Service
public class ProductService {

	
	@Autowired
	ProductDao productDao;
	
	
	
	public ResponseEntity<String> addNewProduct(Map<String, String> requestMap) {
		try {
			System.out.println("RequestMap: "+requestMap);
			if(validateProductMap(requestMap,false)) {
				productDao.save(getProductFromMap(requestMap,false));
				return ResponseEntity.status(HttpStatus.OK).body("Product Added Successfully");
			}return ResponseEntity.badRequest().body("Invalid Data");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return ResponseEntity.internalServerError().body("Internal Server Error");
	}
//.................
	
	
private Product getProductFromMap(Map<String, String> requestMap, boolean isAdd) {
	Category category = new Category();	
	category.setCategoryId(Integer.parseInt(requestMap.get("categoryId")));
	
	Product product = new Product();
//	if(!isAdd)
	if(!isAdd && requestMap.containsKey("productId") && requestMap.get("productId") != null){
		product.setProductId(Integer.parseInt(requestMap.get("productId")));
	}else {
		product.setStatus("true");
	}
	product.setCategory(category);
	product.setProductName(requestMap.get("productName"));
	product.setProductDescription(requestMap.get("productDescription"));
	product.setProductUnitPrice(Double.parseDouble(requestMap.get("productUnitPrice")));
	product.setProductQuantity(Integer.parseInt(requestMap.get("productQuantity")));
	product.setProductImage(requestMap.get("productImage"));
	if(isAdd) {product.setStatus("true");}
		return product;
	}

//..............

	public ResponseEntity<List<ProductWrapper>> getAllProduct() {
		try {
			List<ProductWrapper> product= productDao.getAllProduct();
			return new ResponseEntity<>(product,HttpStatus.OK);
		}catch(Exception ex){
			ex.printStackTrace();
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
//.................
	

//	public ResponseEntity<String> updateProduct(Map<String, String> requestMap) {
//		try {
//			if(validateProductMap(requestMap,true)) {
//			Optional<Product> optional=	productDao.findById(Integer.parseInt(requestMap.get("productId")));
//			if(!optional.isEmpty()) {
//				Product product = getProductFromMap(requestMap,true);
//				product.setStatus(optional.get().getStatus());
//				productDao.save(product);
//				return ResponseEntity.ok().body("Product Updated Successfully");
//			}else {
//				return ResponseEntity.ok().body("Product Id does not exist");
//			}
//			}else {
//				return ResponseEntity.badRequest().body("Invalid Data");
//			}
//		}catch(Exception ex) {
//			ex.printStackTrace();
//			return ResponseEntity.internalServerError().body("Internal Server Error");
//		}
//		
//	}
	
	public ResponseEntity<String> updateProduct(Map<String, String> requestMap) {
	    try {
	        if (validateProductMap(requestMap, true)) {
	            Optional<Product> optional = productDao.findById(Integer.parseInt(requestMap.get("productId")));
	            
	            if (optional.isPresent()) {
	                Product product = optional.get();

	                // Safely update fields from requestMap
	                Category category = new Category();
	                category.setCategoryId(Integer.parseInt(requestMap.get("categoryId")));
	                product.setCategory(category);

	                product.setProductName(requestMap.get("productName"));
	                product.setProductDescription(requestMap.get("productDescription"));
	                product.setProductUnitPrice(Float.parseFloat(requestMap.get("productUnitPrice")));
	                product.setProductQuantity(Integer.parseInt(requestMap.get("productQuantity")));
	                product.setProductImage(requestMap.get("productImage"));
	                // productId and status are not touched

	                productDao.save(product);  // JPA now performs an UPDATE, not INSERT
	                return ResponseEntity.ok().body("Product Updated Successfully");
	            } else {
	                return ResponseEntity.ok().body("Product ID does not exist");
	            }
	        } else {
	            return ResponseEntity.badRequest().body("Invalid Data");
	        }
	    } catch (Exception ex) {
	        ex.printStackTrace();
	        return ResponseEntity.internalServerError().body("Internal Server Error");
	    }
	}
	
//.................
	

	public ResponseEntity<String> deleteProduct(Integer productId) {
		try {
			Optional optional = productDao.findById(productId);
			if(!optional.isEmpty()) {
				productDao.deleteById(productId);
				return ResponseEntity.ok().body("Product deleted");
			}
			return ResponseEntity.ok().body("Product Id does not exist");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
        return ResponseEntity.internalServerError().body("Internal Server Error");
	}
	
//...............
	

	public ResponseEntity<String> updateStatus(Map<String, String> requestMap) {
		try {
			Optional optional = productDao.findById(Integer.parseInt(requestMap.get("productId")));
			if(!optional.isEmpty()) {
			productDao.updateProductStatus(requestMap.get("status"), Integer.parseInt(requestMap.get("productId")));
			return ResponseEntity.ok().body("Product Status updated Successfully");
			}
			return ResponseEntity.ok().body("Product Id does not exist");
		}catch(Exception ex) {
			ex.printStackTrace();
			}
        return ResponseEntity.internalServerError().body("Internal Server Error");
	}
	
//................
	
	public ResponseEntity<List<ProductWrapper>> getByCategory(Integer categoryId) {
		try {
			return new ResponseEntity<>(productDao.getProductByCategory(categoryId),HttpStatus.OK);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return null;
	}
	
//..............
	
	public ResponseEntity<List<ProductWrapper>> getProductById(Integer productId) {
		try {
			return new ResponseEntity<>(productDao.getProductById(productId),HttpStatus.OK);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return null;
	}


//...................................................

	private boolean validateProductMap(Map<String, String> requestMap, boolean validateId) {
		if(requestMap.containsKey("productName")) {
			if(requestMap.containsKey("productId") && validateId) {
				return true;
			}else if(!validateId) {
				return true;
			}
		}
		return false;
	}

}
