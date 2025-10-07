package com.sboot.dto;

import java.time.LocalDate;

public class SupplierOrderResponse {
    private Long supplierId;
    private String supplierName;
    private LocalDate supplierOrderDate;
    private LocalDate supplierExpDeliveryDate;
    private String supplierDeliveryStatus;
    private Double amount;
    private String createdBy; // User name

    public SupplierOrderResponse(Long supplierId, String supplierName, 
            LocalDate supplierOrderDate, LocalDate supplierExpDeliveryDate, 
            String supplierDeliveryStatus, Double amount, String createdBy) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.supplierOrderDate = supplierOrderDate;
        this.supplierExpDeliveryDate = supplierExpDeliveryDate;
        this.supplierDeliveryStatus = supplierDeliveryStatus;
        this.amount = amount;
        this.createdBy = createdBy;
    }

	public Long getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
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

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

    
    
    // getters & setters
}
