package com.sboot.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "SupplierOrder")
public class SupplierOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "supplierOrder_seq")
    @SequenceGenerator(name = "supplierOrder_seq", sequenceName = "supplierOrder_seq", allocationSize = 1)
	@Column(name = "SUPPLIERORDERID")
    private Long supplierOrderId;

    @ManyToOne
    @JoinColumn(name = "supplierId")
    private Supplier supplier;

    @Column(name="SUPPLIERORDERDATE")
    private LocalDate supplierOrderDate;

    @Column(name="SUPPLIEREXPDELIVERYDATE")
    private LocalDate supplierExpDeliveryDate;

    @Column(name="SUPPLIERDELIVERYDATE")
    private String supplierDeliveryStatus;

    @Column(name="AMOUNT")
    private double amount;

    @ManyToOne
    @JoinColumn(name = "createdBy",referencedColumnName = "userId")
    private User user;

    @JsonIgnore
    @OneToMany(mappedBy = "supplierOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SupplierOrderItem> items  = new ArrayList<>();

	public SupplierOrder() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getSupplierOrderId() {
		return supplierOrderId;
	}

	public void setSupplierOrderId(Long supplierOrderId) {
		this.supplierOrderId = supplierOrderId;
	}

	public Supplier getSupplier() {
		return supplier;
	}

	public void setSupplier(Supplier supplier) {
		this.supplier = supplier;
	}

	public LocalDate getSupplierOrderDate() {
		return supplierOrderDate;
	}

	public void setSupplierOrderDate(LocalDate supplierOrderDate) {
		this.supplierOrderDate = supplierOrderDate;
	}

	public LocalDate getSupplierExpDeliveryDate() {
		return supplierExpDeliveryDate;
	}

	public void setSupplierExpDeliveryDate(LocalDate supplierExpDeliveryDate) {
		this.supplierExpDeliveryDate = supplierExpDeliveryDate;
	}

	public String getSupplierDeliveryStatus() {
		return supplierDeliveryStatus;
	}

	public void setSupplierDeliveryStatus(String supplierDeliveryStatus) {
		this.supplierDeliveryStatus = supplierDeliveryStatus;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<SupplierOrderItem> getItems() {
		return items;
	}

	public void setItems(List<SupplierOrderItem> items) {
		this.items = items;
	}

	public SupplierOrder(Long supplierOrderId, Supplier supplier, LocalDate supplierOrderDate,
			LocalDate supplierExpDeliveryDate, String supplierDeliveryStatus, double amount, User user,
			List<SupplierOrderItem> items) {
		super();
		this.supplierOrderId = supplierOrderId;
		this.supplier = supplier;
		this.supplierOrderDate = supplierOrderDate;
		this.supplierExpDeliveryDate = supplierExpDeliveryDate;
		this.supplierDeliveryStatus = supplierDeliveryStatus;
		this.amount = amount;
		this.user = user;
		this.items = items;
	};

	
    
    
    
}