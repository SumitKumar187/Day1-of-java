package com.sboot.Dao;

import java.util.List;

import org.springframework.data.jdbc.repository.query.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;
import com.sboot.entity.Product;
import com.sboot.wrapper.ProductWrapper;


@Repository
public interface ProductDao extends JpaRepository<Product,Integer>{

	@Query(name="Product.getAllProduct")
	List<ProductWrapper> getAllProduct();

	@Modifying
	@Transactional
	@Query(name="Product.updateProductStatus")
    int updateProductStatus(@Param("status")String status,@Param("productId") Integer productId);
	
	@Query(name="Product.getProductByCategory")
	List<ProductWrapper> getProductByCategory(@Param ("categoryId") Integer categoryId);
	
	@Query(name="Product.getProductById")
	List<ProductWrapper> getProductById(@Param ("productId") Integer productId);
}
