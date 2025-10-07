package com.sboot.dto;

import java.time.LocalDate;
import java.util.List;

public class SupplierOrderRequest {
    private Long supplierId;
    private LocalDate supplierOrderDate;
    private LocalDate supplierExpDeliveryDate;
    private String supplierDeliveryStatus;
    private double amount;
    private String createdByUserId;
    private List<SupplierOrderItemRequest> items;
    
  private String supplierName;
  private String supplierNumber;
  private String supplierEmail;
  private String supplierContactPerson;
  private String address;
  private List<RawMaterialRequest> rawMaterials;
	
    public Long getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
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
	public String getCreatedByUserId() {
		return createdByUserId;
	}
	public void setCreatedByUserId(String createdByUserId) {
		this.createdByUserId = createdByUserId;
	}
	public List<SupplierOrderItemRequest> getItems() {
		return items;
	}
	public void setItems(List<SupplierOrderItemRequest> items) {
		this.items = items;
	}
	
	public String getSupplierName() {
      return supplierName;
  }

  public void setSupplierName(String supplierName) {
      this.supplierName = supplierName;
  }

  public String getSupplierNumber() {
      return supplierNumber;
  }

  public void setSupplierNumber(String supplierNumber) {
      this.supplierNumber = supplierNumber;
  }

  public String getSupplierEmail() {
      return supplierEmail;
  }

  public void setSupplierEmail(String supplierEmail) {
      this.supplierEmail = supplierEmail;
  }

  public String getSupplierContactPerson() {
      return supplierContactPerson;
  }

  public void setSupplierContactPerson(String supplierContactPerson) {
      this.supplierContactPerson = supplierContactPerson;
  }

  public String getAddress() {
      return address;
  }

  public void setAddress(String address) {
      this.address = address;
  }

  public List<RawMaterialRequest> getRawMaterials() {
      return rawMaterials;
  }

  public void setRawMaterials(List<RawMaterialRequest> rawMaterials) {
      this.rawMaterials = rawMaterials;
  }

    // Getters and Setters
    
}


//package com.sboot.dto;
//
//import java.util.List;
//
//public class SupplierOrderRequest {
//    private String supplierName;
//    private String supplierNumber;
//    private String supplierEmail;
//    private String supplierContactPerson;
//    private String address;
//    private List<RawMaterialRequest> rawMaterials;
//
//    public String getSupplierName() {
//        return supplierName;
//    }
//
//    public void setSupplierName(String supplierName) {
//        this.supplierName = supplierName;
//    }
//
//    public String getSupplierNumber() {
//        return supplierNumber;
//    }
//
//    public void setSupplierNumber(String supplierNumber) {
//        this.supplierNumber = supplierNumber;
//    }
//
//    public String getSupplierEmail() {
//        return supplierEmail;
//    }
//
//    public void setSupplierEmail(String supplierEmail) {
//        this.supplierEmail = supplierEmail;
//    }
//
//    public String getSupplierContactPerson() {
//        return supplierContactPerson;
//    }
//
//    public void setSupplierContactPerson(String supplierContactPerson) {
//        this.supplierContactPerson = supplierContactPerson;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }
//
//    public List<RawMaterialRequest> getRawMaterials() {
//        return rawMaterials;
//    }
//
//    public void setRawMaterials(List<RawMaterialRequest> rawMaterials) {
//        this.rawMaterials = rawMaterials;
//    }
//}
