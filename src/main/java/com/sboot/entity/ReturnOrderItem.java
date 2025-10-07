package com.sboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="ReturnOrderItem")
public class ReturnOrderItem {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "return_sequence")
    @SequenceGenerator(name = "return_sequence", sequenceName = "return_sequence", allocationSize = 1)
	private Integer returnId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="CUSTOMERORDERID", referencedColumnName="customerOrderId", nullable = false)
	private CustomerOrder customerOrderId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="COIPRODUCT", referencedColumnName="productId", nullable = false)
	private Product productId;
	
	private Integer quantity;
	
	private String reason;
	
	
	public ReturnOrderItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ReturnOrderItem(Integer returnId, CustomerOrder customerOrderId, Product productId, String reason, Integer quantity) {
		super();
		this.returnId = returnId;
		this.customerOrderId = customerOrderId;
		this.productId = productId;
		this.quantity=quantity;
		this.reason = reason;
		
	}
	public Integer getReturnId() {
		return returnId;
	}
	public void setReturnId(Integer returnId) {
		this.returnId = returnId;
	}
	public CustomerOrder getCustomerOrderId() {
		return customerOrderId;
	}
	public void setCustomerOrderId(CustomerOrder customerOrderId) {
		this.customerOrderId = customerOrderId;
	}
	public Product getProductId() {
		return productId;
	}
	public void setProductId(Product productId) {
		this.productId = productId;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	
	
	
}
