////package com.sboot.entity;
////
////import java.time.LocalDate;
////import java.time.LocalDateTime;
////import java.util.List;
////
////import com.fasterxml.jackson.annotation.JsonIgnore;
////
////import jakarta.persistence.CascadeType;
////import jakarta.persistence.Column;
////import jakarta.persistence.Entity;
////import jakarta.persistence.EnumType;
////import jakarta.persistence.Enumerated;
////import jakarta.persistence.GeneratedValue;
////import jakarta.persistence.GenerationType;
////import jakarta.persistence.Id;
////import jakarta.persistence.JoinColumn;
////import jakarta.persistence.ManyToOne;
////import jakarta.persistence.OneToMany;
////import jakarta.persistence.PrePersist;
////import jakarta.persistence.SequenceGenerator;
////import jakarta.persistence.Table;
////
////@Entity
////@Table(name = "CustomerOrder")
////public class CustomerOrder {
////
////	@Id
////	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "customerOrder_seq")
////    @SequenceGenerator(name = "customerOrder_seq", sequenceName = "customerOrder_seq", allocationSize = 1)
////	@Column(name = "CUSTOMERORDERID")
////	private Long customerOrderId;
////	
////	@ManyToOne
////	@JoinColumn(name="CUSTOMERNAME", referencedColumnName ="customerId")
////	private Customer customer;
////	
////	@Column(name="CUSTOMERORDERDATE")
////	private LocalDateTime customerOrderDate;
////	
////	@Column(name="CUSTOMEREXPDELIVERYDATE")
////	private LocalDate customerExpDeliveryDate;
////	
////	@Column(name="CUSTOMERDELIVERYDATE")
////	private LocalDate customerDeliveryDate;
////
////	@Column(name="CUSTOMERDELIVERYSTATUS")
////	@Enumerated(EnumType.STRING)   //change..........
////	private DeliveryStatus customerDeliveryStatus;
////	
////	@Column(name="STATUSUPDATEDAT")    //added........
////	private LocalDateTime statusUpdatedAt;
////	
////	@JsonIgnore
////	@OneToMany(mappedBy="customerOrder", cascade = CascadeType.ALL,orphanRemoval = true)
////	private List<CustomerOrderItem> items;
////	
////	@Column(name="AMOUNT")
////	private double amount;
////	
////	@ManyToOne
////    @JoinColumn(name = "CREATEDBY", referencedColumnName = "USERID")
////    private User user;
////	
////	
////	@PrePersist
////	public void onCreate() {
////	    this.customerDeliveryStatus = DeliveryStatus.PENDING;
////	    this.statusUpdatedAt = LocalDateTime.now();
////	}
////	
////	
////
////	public LocalDateTime getStatusUpdatedAt() {
////		return statusUpdatedAt;
////	}
////
////
////
////	public void setStatusUpdatedAt(LocalDateTime statusUpdatedAt) {
////		this.statusUpdatedAt = statusUpdatedAt;
////	}
////
////
////
////	public void setCustomerDeliveryStatus(DeliveryStatus customerDeliveryStatus) {
////		this.customerDeliveryStatus = customerDeliveryStatus;
////	}
////
////
////
////	public CustomerOrder() {
////		super();
////		// TODO Auto-generated constructor stub
////	}
////
////	public CustomerOrder(Long customerOrderId, Customer customer, LocalDateTime customerOrderDate,
////			LocalDate customerExpDeliveryDate, String customerDeliveryStatus,
////			List<CustomerOrderItem> items, double amount, User user) {  //  LocalDate customerDeliveryDate,
////		super();
////		this.customerOrderId = customerOrderId;
////		this.customer = customer;
////		this.customerOrderDate = customerOrderDate;
////		this.customerExpDeliveryDate = customerExpDeliveryDate;
////		this.customerDeliveryDate = customerDeliveryDate;
////	//	this.customerDeliveryStatus = customerDeliveryStatus;
////		this.items = items;
////		this.amount = amount;
////		this.user = user;
////	}
////
////	public Long getCustomerOrderId() {
////		return customerOrderId;
////	}
////
////	public void setCustomerOrderId(Long customerOrderId) {
////		this.customerOrderId = customerOrderId;
////	}
////
////	public Customer getCustomer() {
////		return customer;
////	}
////
////	public void setCustomer(Customer customer) {
////		this.customer = customer;
////	}
////
////	public LocalDateTime getCustomerOrderDate() {
////		return customerOrderDate;
////	}
////
////	public void setCustomerOrderDate(LocalDateTime customerOrderDate) {
////		this.customerOrderDate = customerOrderDate;
////	}
////
////	public LocalDate getCustomerExpDeliveryDate() {
////		return customerExpDeliveryDate;
////	}
////
////	public void setCustomerExpDeliveryDate(LocalDate customerExpDeliveryDate) {
////		this.customerExpDeliveryDate = customerExpDeliveryDate;
////	}
////
////	public LocalDate getCustomerDeliveryDate() {
////		return customerDeliveryDate;
////	}
////
////	public void setCustomerDeliveryDate(LocalDate customerDeliveryDate) {
////		this.customerDeliveryDate = customerDeliveryDate;
////	}
////
//////	public String getCustomerDeliveryStatus() {
//////		return customerDeliveryStatus;
//////	}
//////
//////	public void setCustomerDeliveryStatus(String customerDeliveryStatus) {
//////		this.customerDeliveryStatus = customerDeliveryStatus;
//////	}
////
////	public List<CustomerOrderItem> getItems() {
////		return items;
////	}
////
////	public void setItems(List<CustomerOrderItem> items) {
////		this.items = items;
////	}
////
////	public double getAmount() {
////		return amount;
////	}
////
////	public void setAmount(double amount) {
////		this.amount = amount;
////	}
////
////	public User getUser() {
////		return user;
////	}
////
////	public void setUser(User user) {
////		this.user = user;
////	}
////    
////
////	
////	
////	
////	
////	
////	
////}
//
//
//
//package com.sboot.entity;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.util.List;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "CustomerOrder")
//public class CustomerOrder {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "customerOrder_seq")
//    @SequenceGenerator(name = "customerOrder_seq", sequenceName = "customerOrder_seq", allocationSize = 1)
//    @Column(name = "CUSTOMERORDERID")
//    private Long customerOrderId;
//
//    @ManyToOne
//    @JoinColumn(name = "CUSTOMERNAME", referencedColumnName = "customerId")
//    private Customer customer;
//
//    @Column(name = "CUSTOMERORDERDATE")
//    private LocalDateTime customerOrderDate;
//
//    @Column(name = "CUSTOMEREXPDELIVERYDATE")
//    private LocalDate customerExpDeliveryDate;
//
//    @Column(name = "CUSTOMERDELIVERYDATE")
//    private LocalDate customerDeliveryDate;
//
//    @Column(name = "CUSTOMERDELIVERYSTATUS")
//    @Enumerated(EnumType.STRING)
//    private DeliveryStatus customerDeliveryStatus;
//
//    @Column(name = "STATUSUPDATEDAT")
//    private LocalDateTime statusUpdatedAt;
//
//    @JsonIgnore
//    @OneToMany(mappedBy = "customerOrder", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<CustomerOrderItem> items;
//
//    @Column(name = "AMOUNT")
//    private double amount;
//
//    @ManyToOne
//    @JoinColumn(name = "CREATEDBY", referencedColumnName = "USERID")
//    private User user;
//
//    @PrePersist
//    public void onCreate() {
//        this.customerDeliveryStatus = DeliveryStatus.PENDING;
//        this.statusUpdatedAt = LocalDateTime.now();
//    }
//    
////    @PreUpdate
////    public void onUpdate() {
////        if (this.statusUpdatedAt == null) {
////            this.statusUpdatedAt = LocalDateTime.now();
////        }
////    }
//
//    // ✅ Correct getter/setter for DeliveryStatus
//    public DeliveryStatus getCustomerDeliveryStatus() {
//        return customerDeliveryStatus;
//    }
//
//    public void setCustomerDeliveryStatus(DeliveryStatus customerDeliveryStatus) {
//        this.customerDeliveryStatus = customerDeliveryStatus;
//    }
//
//    public LocalDateTime getStatusUpdatedAt() {
//        return statusUpdatedAt;
//    }
//
//    public void setStatusUpdatedAt(LocalDateTime statusUpdatedAt) {
//        this.statusUpdatedAt = statusUpdatedAt;
//    }
//
//    public CustomerOrder() {}
//
//    public CustomerOrder(Long customerOrderId, Customer customer, LocalDateTime customerOrderDate,
//                         LocalDate customerExpDeliveryDate, LocalDate customerDeliveryDate,
//                         DeliveryStatus customerDeliveryStatus, List<CustomerOrderItem> items,
//                         double amount, User user) {
//        this.customerOrderId = customerOrderId;
//        this.customer = customer;
//        this.customerOrderDate = customerOrderDate;
//        this.customerExpDeliveryDate = customerExpDeliveryDate;
//        this.customerDeliveryDate = customerDeliveryDate;
//        this.customerDeliveryStatus = customerDeliveryStatus;
//        this.items = items;
//        this.amount = amount;
//        this.user = user;
//    }
//
//    // ✅ other getters/setters unchanged
//
//    public Long getCustomerOrderId() { return customerOrderId; }
//    public void setCustomerOrderId(Long customerOrderId) { this.customerOrderId = customerOrderId; }
//
//    public Customer getCustomer() { return customer; }
//    public void setCustomer(Customer customer) { this.customer = customer; }
//
//    public LocalDateTime getCustomerOrderDate() { return customerOrderDate; }
//    public void setCustomerOrderDate(LocalDateTime customerOrderDate) { this.customerOrderDate = customerOrderDate; }
//
//    public LocalDate getCustomerExpDeliveryDate() { return customerExpDeliveryDate; }
//    public void setCustomerExpDeliveryDate(LocalDate customerExpDeliveryDate) { this.customerExpDeliveryDate = customerExpDeliveryDate; }
//
//    public LocalDate getCustomerDeliveryDate() { return customerDeliveryDate; }
//    public void setCustomerDeliveryDate(LocalDate customerDeliveryDate) { this.customerDeliveryDate = customerDeliveryDate; }
//
//    public List<CustomerOrderItem> getItems() { return items; }
//    public void setItems(List<CustomerOrderItem> items) { this.items = items; }
//
//    public double getAmount() { return amount; }
//    public void setAmount(double amount) { this.amount = amount; }
//
//    public User getUser() { return user; }
//    public void setUser(User user) { this.user = user; }
//}



package com.sboot.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "CustomerOrder")
public class CustomerOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "customerOrder_seq")
    @SequenceGenerator(name = "customerOrder_seq", sequenceName = "customerOrder_seq", allocationSize = 1)
    @Column(name = "CUSTOMERORDERID")
    private Long customerOrderId;

    @ManyToOne
    @JoinColumn(name = "CUSTOMERNAME", referencedColumnName = "customerId")
    private Customer customer;

    @Column(name = "CUSTOMERORDERDATE")
    private LocalDateTime customerOrderDate;

    @Column(name = "CUSTOMEREXPDELIVERYDATE")
    private LocalDate customerExpDeliveryDate;

    @Column(name = "CUSTOMERDELIVERYDATE")
    private LocalDate customerDeliveryDate;

    @Column(name = "CUSTOMERDELIVERYSTATUS")
    @Enumerated(EnumType.STRING)
    private DeliveryStatus customerDeliveryStatus;

    @Column(name = "STATUSUPDATEDAT")
    private LocalDateTime statusUpdatedAt;

    @JsonIgnore
    @OneToMany(mappedBy = "customerOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustomerOrderItem> items;

    @Column(name = "AMOUNT")
    private double amount;

    @ManyToOne
    @JoinColumn(name = "CREATEDBY", referencedColumnName = "USERID")
    private User user;

    // ✅ New: Payment fields
    @Column(name = "PAYMENTSTATUS")
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @Column(name = "PAYMENTTOKEN", unique = true)
    private String paymentToken;

    @PrePersist
    public void onCreate() {
        this.customerDeliveryStatus = DeliveryStatus.PENDING;
        this.statusUpdatedAt = LocalDateTime.now();
        this.paymentStatus = PaymentStatus.PENDING;
        this.paymentToken = UUID.randomUUID().toString(); // unique link
    }

    // --- Getters and Setters ---

    public DeliveryStatus getCustomerDeliveryStatus() {
        return customerDeliveryStatus;
    }

    public void setCustomerDeliveryStatus(DeliveryStatus customerDeliveryStatus) {
        this.customerDeliveryStatus = customerDeliveryStatus;
    }

    public LocalDateTime getStatusUpdatedAt() {
        return statusUpdatedAt;
    }

    public void setStatusUpdatedAt(LocalDateTime statusUpdatedAt) {
        this.statusUpdatedAt = statusUpdatedAt;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentToken() {
        return paymentToken;
    }

    public void setPaymentToken(String paymentToken) {
        this.paymentToken = paymentToken;
    }

    public CustomerOrder() {}

    public CustomerOrder(Long customerOrderId, Customer customer, LocalDateTime customerOrderDate,
                         LocalDate customerExpDeliveryDate, LocalDate customerDeliveryDate,
                         DeliveryStatus customerDeliveryStatus, List<CustomerOrderItem> items,
                         double amount, User user, PaymentStatus paymentStatus, String paymentToken) {
        this.customerOrderId = customerOrderId;
        this.customer = customer;
        this.customerOrderDate = customerOrderDate;
        this.customerExpDeliveryDate = customerExpDeliveryDate;
        this.customerDeliveryDate = customerDeliveryDate;
        this.customerDeliveryStatus = customerDeliveryStatus;
        this.items = items;
        this.amount = amount;
        this.user = user;
        this.paymentStatus = paymentStatus;
        this.paymentToken = paymentToken;
    }

    public Long getCustomerOrderId() { return customerOrderId; }
    public void setCustomerOrderId(Long customerOrderId) { this.customerOrderId = customerOrderId; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public LocalDateTime getCustomerOrderDate() { return customerOrderDate; }
    public void setCustomerOrderDate(LocalDateTime customerOrderDate) { this.customerOrderDate = customerOrderDate; }

    public LocalDate getCustomerExpDeliveryDate() { return customerExpDeliveryDate; }
    public void setCustomerExpDeliveryDate(LocalDate customerExpDeliveryDate) { this.customerExpDeliveryDate = customerExpDeliveryDate; }

    public LocalDate getCustomerDeliveryDate() { return customerDeliveryDate; }
    public void setCustomerDeliveryDate(LocalDate customerDeliveryDate) { this.customerDeliveryDate = customerDeliveryDate; }

    public List<CustomerOrderItem> getItems() { return items; }
    public void setItems(List<CustomerOrderItem> items) { this.items = items; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
