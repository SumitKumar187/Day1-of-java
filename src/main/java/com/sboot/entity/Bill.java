//package com.sboot.entity;
//
//import java.io.Serializable;
//
//import jakarta.persistence.*;
//
//
//@NamedQuery(name="Bill.getAllBills",query = "select b from Bill b order by b.billId desc")
//
//
//
//@Entity
//@Table(name = "Bill")
//public class Bill implements Serializable{
//	
//	private static final long serialVersionUID = 1L;
//	
//	@Id
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bill_seq")
//    @SequenceGenerator(name = "bill_seq", sequenceName = "bill_seq", allocationSize = 1)
//	@Column(name = "BILLID")
//	private Integer billId;
//	
//	@Column(name="BILLNUMBER")
//	private String billNumber;
//
//	
//	@ManyToOne
//	@JoinColumn(name="customerName")
//	private Customer customerName; 
//	
//	@Column(name="PAYMENTMETHOD")
//	private String paymentMethod;
//	
//	
//	@Column(name="TOTAL")
//	private double total;
//	
//	@Lob
//	@Column(name="productDetails",columnDefinition="CLOB")
//	private String productDetails;
//	
//	@Column(name="CREATEDBY")
//	private String createdBy;
//
//	public Bill() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	public Bill(Integer billId, String billNumber, Customer customerName,
//			String paymentMethod, double total, String productDetails, String createdBy) {
//		super();
//		this.billId = billId;
//		this.billNumber = billNumber;
//		this.customerName = customerName;
//		this.paymentMethod = paymentMethod;
//		this.total = total;
//		this.productDetails = productDetails;
//		this.createdBy = createdBy;
//	}
//
//	public Integer getBillId() {
//		return billId;
//	}
//
//	public void setBillId(Integer billId) {
//		this.billId = billId;
//	}
//
//	public String getBillNumber() {
//		return billNumber;
//	}
//
//	public void setBillNumber(String billNumber) {
//		this.billNumber = billNumber;
//	}
//
//	public Customer getCustomerName() {
//		return customerName;
//	}
//
//	public void setCustomerName(Customer customerName) {
//		this.customerName = customerName;
//	}
//
//
//	public String getPaymentMethod() {
//		return paymentMethod;
//	}
//
//	public void setPaymentMethod(String paymentMethod) {
//		this.paymentMethod = paymentMethod;
//	}
//
//	public double getTotal() {
//		return total;
//	}
//
//	public void setTotal(double total) {
//		this.total = total;
//	}
//
//	public String getProductDetails() {
//		return productDetails;
//	}
//
//	public void setProductDetails(String productDetails) {
//		this.productDetails = productDetails;
//	}
//
//	public String getCreatedBy() {
//		return createdBy;
//	}
//
//	public void setCreatedBy(String createdBy) {
//		this.createdBy = createdBy;
//	}
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	
//}
//
//
package com.sboot.entity;

import java.io.Serializable;
import jakarta.persistence.*;

@NamedQuery(
    name = "Bill.getAllBills",
    query = "select b from Bill b order by b.billId desc"
)

@Entity
@Table(name = "Bill")
public class Bill implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bill_seq")
    @SequenceGenerator(name = "bill_seq", sequenceName = "bill_seq", allocationSize = 1)
    @Column(name = "BILLID")
    private Integer billId;

    @Column(name = "BILLNUMBER")
    private String billNumber;

    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "customerId")
    private Customer customer;
    
    @ManyToOne
    @JoinColumn(name="order_id")
    private CustomerOrder order;


    
	@Column(name = "PAYMENTMETHOD")
    private String paymentMethod;

    @Column(name = "TOTAL")
    private double total;

    @Lob
    @Column(name = "productDetails", columnDefinition = "CLOB")
    private String productDetails;

    @Column(name = "CREATEDBY")
    private String createdBy;

    public Bill(Integer billId, String billNumber, Customer customer, CustomerOrder order, String paymentMethod,
			double total, String productDetails, String createdBy) {
		super();
		this.billId = billId;
		this.billNumber = billNumber;
		this.customer = customer;
		this.order = order;
		this.paymentMethod = paymentMethod;
		this.total = total;
		this.productDetails = productDetails;
		this.createdBy = createdBy;
	}

	public Bill() {}

//    public Bill(Integer billId, String billNumber, Customer customer,
//                String paymentMethod, double total, String productDetails, String createdBy) {
//        this.billId = billId;
//        this.billNumber = billNumber;
//        this.customer = customer;
//        this.paymentMethod = paymentMethod;
//        this.total = total;
//        this.productDetails = productDetails;
//        this.createdBy = createdBy;
//    }

    public Integer getBillId() {
        return billId;
    }

    public void setBillId(Integer billId) {
        this.billId = billId;
    }

    public String getBillNumber() {
        return billNumber;
    }

    public void setBillNumber(String billNumber) {
        this.billNumber = billNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getProductDetails() {
        return productDetails;
    }

    public void setProductDetails(String productDetails) {
        this.productDetails = productDetails;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
    
    public CustomerOrder getOrder() {
		return order;
	}

	public void setOrder(CustomerOrder order) {
		this.order = order;
	}

	
}
