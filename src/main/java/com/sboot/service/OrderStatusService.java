package com.sboot.service;

import com.sboot.Dao.CustomerOrderDao;
import com.sboot.entity.CustomerOrder;
import com.sboot.entity.DeliveryStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderStatusService {

    @Autowired
    private CustomerOrderDao orderDao;

    // Runs every 1 minute
    @Scheduled(fixedRate = 60000)
    public void updateOrderStatuses() {
        List<CustomerOrder> activeOrders = orderDao.findByCustomerDeliveryStatusNot(DeliveryStatus.DELIVERED);

        LocalDateTime now = LocalDateTime.now();

        for (CustomerOrder order : activeOrders) {
        	
        	LocalDateTime lastUpdated = order.getStatusUpdatedAt();

            if (lastUpdated == null) {
                // initialize if missing
                lastUpdated = order.getCustomerOrderDate() != null 
                                ? order.getCustomerOrderDate()
                                : now;
                order.setStatusUpdatedAt(lastUpdated);
            }
        	
        	
        	
            long minutes = Duration.between(order.getStatusUpdatedAt(), now).toMinutes();

            switch (order.getCustomerDeliveryStatus()) {
                case PENDING:
                    if (minutes >= 1) {
                        order.setCustomerDeliveryStatus(DeliveryStatus.IN_TRANSIT);
                        order.setStatusUpdatedAt(now);
                    }
                    break;

                case IN_TRANSIT:
                    if (minutes >= 2) {
                        order.setCustomerDeliveryStatus(DeliveryStatus.OUT_FOR_DELIVERY);
                        order.setStatusUpdatedAt(now);
                    }
                    break;

                case OUT_FOR_DELIVERY:
                    if (minutes >= 2) {
                        order.setCustomerDeliveryStatus(DeliveryStatus.DELIVERED);
                        order.setStatusUpdatedAt(now);
                        order.setCustomerDeliveryDate(now.toLocalDate());
                    }
                    break;

                default:
                    break;
            }
        }

        orderDao.saveAll(activeOrders);
    }
}
