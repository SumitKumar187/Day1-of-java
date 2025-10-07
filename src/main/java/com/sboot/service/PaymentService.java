package com.sboot.service;

import com.sboot.Dao.CustomerOrderDao;
import com.sboot.entity.CustomerOrder;
import com.sboot.entity.PaymentStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private CustomerOrderDao orderDao;

    public String processPayment(String token) {
        Optional<CustomerOrder> optionalOrder = orderDao.findByPaymentToken(token);

        if (optionalOrder.isEmpty()) {
            return "❌ Invalid payment link!";
        }

        CustomerOrder order = optionalOrder.get();

        if (order.getPaymentStatus() == PaymentStatus.DONE) {
            return "✅ Payment already completed for this order.";
        }

        // mark as paid
        order.setPaymentStatus(PaymentStatus.DONE);
        orderDao.save(order);

        return "🎉 Payment successful! Thank you for your order.";
    }
}
