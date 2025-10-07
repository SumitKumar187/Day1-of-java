package com.sboot.entity;

import java.io.*;

import org.springframework.data.jdbc.repository.query.Query;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.*;


@NamedQuery(name="Product.getAllProduct",query = "select new com.sboot.wrapper.ProductWrapper(p.productId,p.productName,"
		+ "p.productDescription,p.productUnitPrice,p.productQuantity,p.status,p.category.categoryId,p.category.categoryName) from Product p")
@NamedQuery(name="Product.updateProductStatus",query="UPDATE Product p set p.status=:status where p.productId=:productId")

@NamedQuery(name="Product.getProductByCategory",query="select new com.sboot.wrapper.ProductWrapper(p.productId,p.productName) from Product p where p.category.categoryId=:categoryId and p.status='true'")

@NamedQuery(name="Product.getProductById",query="select new com.sboot.wrapper.ProductWrapper(p.productId,p.productName,p.productDescription,p.productUnitPrice) from Product p where p.productId=:productId")




@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name="Product")
public class Product implements Serializable{
	
	public static final Long serialVersionUid = 123456L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_sequence")
    @SequenceGenerator(name = "product_sequence", sequenceName = "product_sequence", allocationSize = 1)
	@Column(name = "PRODUCTID")
	private Integer productId;
	
	@Column(name="PRODUCTNAME")
	private String productName;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "CATEGORY_FK")
	@JsonBackReference
	private Category category;

	@Column(name="PRODUCTDESCRIPTION")
	private String productDescription;
	
	@Column(name="PRODUCTUNITPRICE")
	private double productUnitPrice;
	
	@Column(name="PRODUCTQUANTITY")
	private Integer productQuantity;
	
	@Column(name="PRODUCTIMAGE")
	private String productImage;

	@Column(name= "STATUS")
	private String status;
	
	// 🆕 New inventory management fields
    @Column(name="THRESHOLD")
    private Integer threshold = 100;  // default low stock threshold

    @Column(name="MAX_QUANTITY")
    private Integer maxQuantity = 1000; // warehouse capacity

    @Enumerated(EnumType.STRING)
    @Column(name="PRODUCTION_STATUS")
    private ProductionStatus productionStatus = ProductionStatus.IDLE;

	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

//	public Product(Integer productId, String productName, Category category, String productDescription,
//			double productUnitPrice, Integer productQuantity, String productImage, String status) {
//		super();
//		this.productId = productId;
//		this.productName = productName;
//		this.category = category;
//		this.productDescription = productDescription;
//		this.productUnitPrice = productUnitPrice;
//		this.productQuantity = productQuantity;
//		this.productImage = productImage;
//		this.status = status;
//	}

	
	public Product(Integer productId, String productName, Category category, String productDescription,
			double productUnitPrice, Integer productQuantity, String productImage, String status, Integer threshold,
			Integer maxQuantity, ProductionStatus productionStatus) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.category = category;
		this.productDescription = productDescription;
		this.productUnitPrice = productUnitPrice;
		this.productQuantity = productQuantity;
		this.productImage = productImage;
		this.status = status;
		this.threshold = threshold;
		this.maxQuantity = maxQuantity;
		this.productionStatus = productionStatus;
	}
	
	
	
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

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public double getProductUnitPrice() {
		return productUnitPrice;
	}

	public void setProductUnitPrice(double productUnitPrice) {
		this.productUnitPrice = productUnitPrice;
	}

	public Integer getProductQuantity() {
		return productQuantity;
	}

	public void setProductQuantity(Integer productQuantity) {
		this.productQuantity = productQuantity;
	}

	public String getProductImage() {
		return productImage;
	}

	public void setProductImage(String productImage) {
		this.productImage = productImage;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getThreshold() { return threshold; }
    public void setThreshold(Integer threshold) { this.threshold = threshold; }

    public Integer getMaxQuantity() { return maxQuantity; }
    public void setMaxQuantity(Integer maxQuantity) { this.maxQuantity = maxQuantity; }

    public ProductionStatus getProductionStatus() { return productionStatus; }
    public void setProductionStatus(ProductionStatus productionStatus) { this.productionStatus = productionStatus; }
	
	
}
