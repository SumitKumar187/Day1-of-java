package com.sboot.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sboot.entity.CustomerOrder;
import com.sboot.entity.DeliveryStatus;

public interface CustomerOrderDao extends JpaRepository<CustomerOrder, Long> {
    List<CustomerOrder> findByCustomer_CustomerName(String customerName);
    List<CustomerOrder> findByUser_UserId(String userId);
    List<CustomerOrder> findByCustomerDeliveryStatusNot(DeliveryStatus status);
    Optional<CustomerOrder> findByPaymentToken(String paymentToken);

}

