//package com.sboot.dto;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//public class CustomerOrderResponse {
//    private Long customerOrderId;
//    private String customerName;
//    private String customerEmail;
//    private Long customerNumber;
//    private String customerAddress;
//    private LocalDateTime customerOrderDate;
//    private LocalDate customerExpDeliveryDate;
//    private LocalDate customerDeliveryDate;
//    private String customerDeliveryStatus;
//    private Double amount;
//    private String userName;   // ✅ only username
//	public Long getCustomerOrderId() {
//		return customerOrderId;
//	}
//	public void setCustomerOrderId(Long customerOrderId) {
//		this.customerOrderId = customerOrderId;
//	}
//	public String getCustomerName() {
//		return customerName;
//	}
//	public void setCustomerName(String customerName) {
//		this.customerName = customerName;
//	}
//	public String getCustomerEmail() {
//		return customerEmail;
//	}
//	public void setCustomerEmail(String customerEmail) {
//		this.customerEmail = customerEmail;
//	}
//	public Long getCustomerNumber() {
//		return customerNumber;
//	}
//	public void setCustomerNumber(Long customerNumber) {
//		this.customerNumber = customerNumber;
//	}
//	public String getCustomerAddress() {
//		return customerAddress;
//	}
//	public void setCustomerAddress(String customerAddress) {
//		this.customerAddress = customerAddress;
//	}
//	public LocalDateTime getCustomerOrderDate() {
//		return customerOrderDate;
//	}
//	public void setCustomerOrderDate(LocalDateTime customerOrderDate) {
//		this.customerOrderDate = customerOrderDate;
//	}
//	public LocalDate getCustomerExpDeliveryDate() {
//		return customerExpDeliveryDate;
//	}
//	public void setCustomerExpDeliveryDate(LocalDate customerExpDeliveryDate) {
//		this.customerExpDeliveryDate = customerExpDeliveryDate;
//	}
//	public LocalDate getCustomerDeliveryDate() {
//		return customerDeliveryDate;
//	}
//	public void setCustomerDeliveryDate(LocalDate customerDeliveryDate) {
//		this.customerDeliveryDate = customerDeliveryDate;
//	}
//	public String getCustomerDeliveryStatus() {
//		return customerDeliveryStatus;
//	}
//	public void setCustomerDeliveryStatus(String customerDeliveryStatus) {
//		this.customerDeliveryStatus = customerDeliveryStatus;
//	}
//	public Double getAmount() {
//		return amount;
//	}
//	public void setAmount(Double amount) {
//		this.amount = amount;
//	}
//	public String getUserName() {
//		return userName;
//	}
//	public void setUserName(String userName) {
//		this.userName = userName;
//	}
//
//    // getters & setters
//    
//}


package com.sboot.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CustomerOrderResponse {
    private Long customerOrderId;
    private String customerName;
    private String customerEmail;
    private Long customerNumber;
    private String customerAddress;
    private LocalDateTime customerOrderDate;
    private LocalDate customerExpDeliveryDate;
    private LocalDate customerDeliveryDate;
    private String customerDeliveryStatus;   // keep as String ✅
    private Double amount;
    private String userName;   // ✅ only username
	public Long getCustomerOrderId() {
		return customerOrderId;
	}
	public void setCustomerOrderId(Long customerOrderId) {
		this.customerOrderId = customerOrderId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerEmail() {
		return customerEmail;
	}
	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}
	public Long getCustomerNumber() {
		return customerNumber;
	}
	public void setCustomerNumber(Long customerNumber) {
		this.customerNumber = customerNumber;
	}
	public String getCustomerAddress() {
		return customerAddress;
	}
	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}
	public LocalDateTime getCustomerOrderDate() {
		return customerOrderDate;
	}
	public void setCustomerOrderDate(LocalDateTime customerOrderDate) {
		this.customerOrderDate = customerOrderDate;
	}
	public LocalDate getCustomerExpDeliveryDate() {
		return customerExpDeliveryDate;
	}
	public void setCustomerExpDeliveryDate(LocalDate customerExpDeliveryDate) {
		this.customerExpDeliveryDate = customerExpDeliveryDate;
	}
	public LocalDate getCustomerDeliveryDate() {
		return customerDeliveryDate;
	}
	public void setCustomerDeliveryDate(LocalDate customerDeliveryDate) {
		this.customerDeliveryDate = customerDeliveryDate;
	}
	public String getCustomerDeliveryStatus() {
		return customerDeliveryStatus;
	}
	public void setCustomerDeliveryStatus(String customerDeliveryStatus) {
		this.customerDeliveryStatus = customerDeliveryStatus;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}

    // getters & setters ...



}
