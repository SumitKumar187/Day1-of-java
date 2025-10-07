package com.sboot.controller;

import com.sboot.Dao.CustomerOrderDao;
import com.sboot.dto.CustomerOrderResponse;
import com.sboot.dto.OrderRequest;
import com.sboot.dto.OrderReturnRequest;
import com.sboot.entity.CustomerOrder;
import com.sboot.service.CustomerOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/order")
public class CustomerOrderController {

    @Autowired
    private CustomerOrderService customerOrderService;
    
    @Autowired
    private CustomerOrderDao orderDao;

    // 1. View all orders
//    @GetMapping("/all")
//    public ResponseEntity<List<CustomerOrder>> getAllOrders() {
//        return customerOrderService.getAllOrders();
//    }

    @GetMapping("/all")
    public ResponseEntity<List<CustomerOrderResponse>> getAllOrders() {
        return ResponseEntity.ok(customerOrderService.getAllOrders());
    }

    
    // 2. Search order by Order ID
    @GetMapping("/{orderId}")
    public ResponseEntity<CustomerOrder> getOrderById(@PathVariable Long orderId) {
        return customerOrderService.getOrderById(orderId);
    }

    // 3. Search orders by Customer Name
    @GetMapping("/customer/{customerName}")
    public ResponseEntity<List<CustomerOrder>> getOrdersByCustomerName(@PathVariable String customerName) {
        return customerOrderService.getOrdersByCustomerName(customerName);
    }

    // 4. Search orders by User ID (createdBy)
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CustomerOrder>> getOrdersByUserId(@PathVariable String userId) {
        return customerOrderService.getOrdersByUserId(userId);
    }

    // 5. Create new order
    @PostMapping("/create")
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest order) {
        return customerOrderService.createOrderFromDTO(order);
    }

    // 6. Update existing order
    @PutMapping("/update")
    public ResponseEntity<String> updateOrder(@RequestBody CustomerOrder order) {
        return customerOrderService.updateOrder(order);
    }

    // 7. Cancel order (instead of delete)
    @PutMapping("/cancel/{orderId}")
    public ResponseEntity<String> cancelOrder(@PathVariable Long orderId) {
        return customerOrderService.cancelOrder(orderId);
    }
    
    // returning order
    @PostMapping("/return")
    public ResponseEntity<String> returnOrderItem(@RequestBody OrderReturnRequest request) {
        return customerOrderService.returnOrderItem(request);
    }
    
    //added this ...............
    
    @GetMapping("/{orderId}/status")
    public ResponseEntity<String> getOrderStatus(@PathVariable Long orderId) {
        return orderDao.findById(orderId)
                .map(order -> ResponseEntity.ok("Order Status: " + order.getCustomerDeliveryStatus()))
                .orElse(ResponseEntity.notFound().build());
    }

    
}
