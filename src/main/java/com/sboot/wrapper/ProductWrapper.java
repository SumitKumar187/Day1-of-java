package com.sboot.wrapper;

public class ProductWrapper {

	private Integer productId;
	private String productName;
	private String productDescription;
	private Double productUnitPrice;
	private Integer productQuantity;
	private String status;
	private Integer categoryId;
	private String categoryName;
	
	
	public ProductWrapper() {}
	
	public ProductWrapper(Integer productId,String productName,String productDescription,double productUnitPrice,Integer productQuantity,
			String status,Integer categoryId,String categoryName) {
		
		this.productId=productId;
		this.productName=productName;
		this.productDescription=productDescription;
		this.productUnitPrice=productUnitPrice;
		this.productQuantity=productQuantity;
		this.status=status;
		this.categoryId=categoryId;
		this.categoryName=categoryName;
	}
	
	
	public ProductWrapper(Integer productId,String productName) {
		this.productId=productId;
		this.productName=productName;
	}
	
	public ProductWrapper(Integer productId,String productName,String productDescription,double productUnitPrice) {
		this.productId=productId;
		this.productName=productName;
		this.productDescription=productDescription;
		this.productUnitPrice=productUnitPrice;
	}
	
//...........Getter and Setter.............

	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public Double getProductUnitPrice() {
		return productUnitPrice;
	}

	public void setProductUnitPrice(Double productUnitPrice) {
		this.productUnitPrice = productUnitPrice;
	}

	public Integer getProductQuantity() {
		return productQuantity;
	}

	public void setProductQuantity(Integer productQuantity) {
		this.productQuantity = productQuantity;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	
	
	
	
	
	
}
