package com.sboot.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "SupplierOrderItem")
public class SupplierOrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "supplierOrderItem_seq")
	 @SequenceGenerator(name = "supplierOrderItem_seq", sequenceName = "supplierOrderItem_seq", allocationSize = 1)
	 @Column(name = "SOIID")
    private Long soiId;

    @ManyToOne
    @JoinColumn(name = "supplierOrderId", referencedColumnName="supplierOrderId")
    private SupplierOrder supplierOrder;

    @ManyToOne
    @JoinColumn(name = "rawMaterialId", referencedColumnName="rwId")
    private RawMaterial rawMaterial;

    @Column(name="QUANTITY")
    private int quantity;

    @Column(name="SOICOST")
	 private double soiCost;

    
    
    
    
    
	public SupplierOrderItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	@Override
	public String toString() {
		return "SupplierOrderItem [soiId=" + soiId + ", supplierOrder=" + supplierOrder + ", rawMaterial=" + rawMaterial
				+ ", quantity=" + quantity + ", soiCost=" + soiCost + "]";
	}



	public SupplierOrderItem(Long soiId, SupplierOrder supplierOrder, RawMaterial rawMaterial, int quantity,
			double soiCost) {
		super();
		this.soiId = soiId;
		this.supplierOrder = supplierOrder;
		this.rawMaterial = rawMaterial;
		this.quantity = quantity;
		this.soiCost = soiCost;
	}



	public Long getSoiId() {
		return soiId;
	}

	public void setSoiId(Long soiId) {
		this.soiId = soiId;
	}

	public SupplierOrder getSupplierOrder() {
		return supplierOrder;
	}

	public void setSupplierOrder(SupplierOrder supplierOrder) {
		this.supplierOrder = supplierOrder;
	}

	public RawMaterial getRawMaterial() {
		return rawMaterial;
	}

	public void setRawMaterial(RawMaterial rawMaterial) {
		this.rawMaterial = rawMaterial;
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
