package com.sboot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;


@Entity
@Table(name = "CustomerOrderItem")
public class CustomerOrderItem {

	 @Id
	 @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "customerOrderItem_seq")
	 @SequenceGenerator(name = "customerOrderItem_seq", sequenceName = "customerOrderItem_seq", allocationSize = 1)
	 @Column(name = "COIID")
	 private Integer coiId;
	 
	 @ManyToOne
	 @JoinColumn(name="CUSTOMERORDERID", referencedColumnName="customerOrderId")
	 private CustomerOrder customerOrder;
	 
	 @ManyToOne
	 @JoinColumn(name="COIPRODUCT", referencedColumnName="productId")
	 private Product product;
	 
	 @Column(name="QUANTITY")
	 private Integer quantity;
	 
	 @Column(name="COICOST")
	 private double coiCost;

	public CustomerOrderItem() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CustomerOrderItem(Integer coiId, CustomerOrder customerOrder, Product product, Integer quantity,
			double coiCost) {
		super();
		this.coiId = coiId;
		this.customerOrder = customerOrder;
		this.product = product;
		this.quantity = quantity;
		this.coiCost = coiCost;
	}

	public Integer getCoiId() {
		return coiId;
	}

	public void setCoiId(Integer coiId) {
		this.coiId = coiId;
	}

	public CustomerOrder getCustomerOrder() {
		return customerOrder;
	}

	public void setCustomerOrder(CustomerOrder customerOrder) {
		this.customerOrder = customerOrder;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public double getCoiCost() {
		return coiCost;
	}

	public void setCoiCost(double coiCost) {
		this.coiCost = coiCost;
	}
	
	
	 
	
	
}
