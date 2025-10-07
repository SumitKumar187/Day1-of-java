//package com.sboot.entity;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "SUPPLIERS")
//public class Supplier {
//	
//	
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "supplier_seq")
//    @SequenceGenerator(name = "supplier_seq", sequenceName = "supplier_seq", allocationSize = 1)
//    @Column(name = "SUPPLIERID")
//    private Long supplierId;
//    
//    @Column(name = "SUPPLIERNAME")
//    private String supplierName;
//    
//    @Column(name = "SUPPLIERNUMBER")
//    private String supplierNumber;
//    
//    @Column(name = "SUPPLIEREMAIL")
//    private String supplierEmail;
//    
//    @Column(name = "SUPPLIERCONTACTPERSON")
//    private String supplierContactPerson;
//
//    @Column(name="SUPPLIERADDRESS")
//    private String address;
//
//	public Supplier() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	public Supplier(Long supplierId, String supplierName, String supplierNumber, String supplierEmail,
//			String supplierContactPerson, String address) {
//		super();
//		this.supplierId = supplierId;
//		this.supplierName = supplierName;
//		this.supplierNumber = supplierNumber;
//		this.supplierEmail = supplierEmail;
//		this.supplierContactPerson = supplierContactPerson;
//		this.address = address;
//	}
//
//	public Long getSupplierId() {
//		return supplierId;
//	}
//
//	public void setSupplierId(Long supplierId) {
//		this.supplierId = supplierId;
//	}
//
//	public String getSupplierName() {
//		return supplierName;
//	}
//
//	public void setSupplierName(String supplierName) {
//		this.supplierName = supplierName;
//	}
//
//	public String getSupplierNumber() {
//		return supplierNumber;
//	}
//
//	public void setSupplierNumber(String supplierNumber) {
//		this.supplierNumber = supplierNumber;
//	}
//
//	public String getSupplierEmail() {
//		return supplierEmail;
//	}
//
//	public void setSupplierEmail(String supplierEmail) {
//		this.supplierEmail = supplierEmail;
//	}
//
//	public String getSupplierContactPerson() {
//		return supplierContactPerson;
//	}
//
//	public void setSupplierContactPerson(String supplierContactPerson) {
//		this.supplierContactPerson = supplierContactPerson;
//	}
//
//	public String getAddress() {
//		return address;
//	}
//
//	public void setAddress(String address) {
//		this.address = address;
//	}
//
//	
//    
//    
//}


package com.sboot.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "SUPPLIERS")
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "supplier_seq")
    @SequenceGenerator(name = "supplier_seq", sequenceName = "supplier_seq", allocationSize = 1)
    @Column(name = "SUPPLIERID")
    private Long supplierId;

    @Column(name = "SUPPLIERNAME")
    private String supplierName;

    @Column(name = "SUPPLIERNUMBER")
    private String supplierNumber;

    @Column(name = "SUPPLIEREMAIL")
    private String supplierEmail;

    @Column(name = "SUPPLIERCONTACTPERSON")
    private String supplierContactPerson;

    @Column(name = "SUPPLIERADDRESS")
    private String address;

    @OneToMany(mappedBy = "supplier", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<RawMaterial> rawMaterials = new ArrayList<>();

    public Supplier() {}

    public Supplier(Long supplierId, String supplierName, String supplierNumber, String supplierEmail,
                    String supplierContactPerson, String address) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.supplierNumber = supplierNumber;
        this.supplierEmail = supplierEmail;
        this.supplierContactPerson = supplierContactPerson;
        this.address = address;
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

    public List<RawMaterial> getRawMaterials() {
        return rawMaterials;
    }

    public void setRawMaterials(List<RawMaterial> rawMaterials) {
        this.rawMaterials = rawMaterials;
        for (RawMaterial rm : rawMaterials) {
            rm.setSupplier(this);
        }
    }
}
