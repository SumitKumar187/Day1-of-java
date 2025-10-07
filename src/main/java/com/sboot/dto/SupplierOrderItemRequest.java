package com.sboot.dto;

public class SupplierOrderItemRequest {
    private Long rawMaterialId;
    private int quantity;
    private double soiCost;
	public Long getRawMaterialId() {
		return rawMaterialId;
	}
	public void setRawMaterialId(Long rawMaterialId) {
		this.rawMaterialId = rawMaterialId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getSoiCost() {
		return soiCost;
	}
	public void setSoiCost(double soiCost) {
		this.soiCost = soiCost;
	}

    
    
    // Getters and Setters
}
