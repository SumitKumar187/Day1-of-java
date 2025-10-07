package com.sboot.service;

import com.sboot.Dao.CustomerDao;
import com.sboot.Dao.CustomerOrderDao;
import com.sboot.Dao.ProductDao;
import com.sboot.Dao.ReturnOrderItemDao;
import com.sboot.Dao.UserDao;
import com.sboot.dto.CustomerOrderResponse;
import com.sboot.dto.OrderItemRequest;
import com.sboot.dto.OrderRequest;
import com.sboot.dto.OrderReturnRequest;
import com.sboot.entity.Customer;
import com.sboot.entity.CustomerOrder;
import com.sboot.entity.CustomerOrderItem;
import com.sboot.entity.DeliveryStatus;
import com.sboot.entity.Product;
import com.sboot.entity.ReturnOrderItem;
import com.sboot.entity.User;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustomerOrderService {

    @Autowired
    private CustomerOrderDao customerOrderDao;

    @Autowired
    private CustomerDao customerDao;

    @Autowired
    private ProductDao productDao;

    @Autowired
    private UserDao userDao;
    
    @Autowired
    private ReturnOrderItemDao returnOrderItemDao;
    
    @Autowired
    private InventoryService inventoryService;

    // ✅ Create Order    
    @Transactional
    public ResponseEntity<String> createOrderFromDTO(OrderRequest dto) {
        try {
            CustomerOrder order = new CustomerOrder();
            order.setCustomerOrderDate(LocalDateTime.now());
            order.setCustomerDeliveryStatus(DeliveryStatus.PENDING); // ✅ Default status
            order.setCustomerExpDeliveryDate(LocalDate.now().plusDays(5)); // ✅ Sample ETA


            Customer customer = customerDao.findById(dto.getCustomerId())
                    .orElseThrow(() -> new RuntimeException("Customer not found"));
            order.setCustomer(customer);
            
            User user = userDao.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            order.setUser(user);

            if (dto.getItems() == null || dto.getItems().isEmpty()) {
                throw new IllegalArgumentException("Order must contain at least one item.");
            }

            
            
            List<CustomerOrderItem> items = new ArrayList<>();
            double totalAmount = 0.0;
            for (OrderItemRequest itemDTO : dto.getItems()) {
                Product product = productDao.findById(itemDTO.getProductId())
                        .orElseThrow(() -> new RuntimeException("Product not found"));

                
             // ✅ Check stock availability
                if (product.getProductQuantity() < itemDTO.getQuantity()) {
                    return ResponseEntity.badRequest()
                            .body("❌ Not enough stock for product: " + product.getProductName());
                }
                
             // ✅ Reduce stock
                product.setProductQuantity(product.getProductQuantity() - itemDTO.getQuantity());
                productDao.save(product);

                
                CustomerOrderItem item = new CustomerOrderItem();
                item.setCustomerOrder(order);
                item.setProduct(product);
                item.setQuantity(itemDTO.getQuantity());
                item.setCoiCost(itemDTO.getUnitPrice());

                totalAmount += itemDTO.getUnitPrice() * itemDTO.getQuantity();
                
                items.add(item);
            }

            order.setItems(items);
            order.setAmount(totalAmount); // ✅ Set total amount
            
            customerOrderDao.save(order);

            return ResponseEntity.ok("Order created successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Failed to create order");
        }
    }


    // ✅ Update Order
    public ResponseEntity<String> updateOrder(CustomerOrder updatedOrder) {
        try {
            Optional<CustomerOrder> existingOpt = customerOrderDao.findById(updatedOrder.getCustomerOrderId());
            if (existingOpt.isEmpty()) {
                return ResponseEntity.status(404).body("Order not found");
            }

            CustomerOrder existing = existingOpt.get();

            existing.setCustomer(updatedOrder.getCustomer());
            existing.setCustomerExpDeliveryDate(updatedOrder.getCustomerExpDeliveryDate());
            existing.setCustomerDeliveryDate(updatedOrder.getCustomerDeliveryDate());
            existing.setCustomerDeliveryStatus(updatedOrder.getCustomerDeliveryStatus());
            existing.setAmount(updatedOrder.getAmount());
            existing.setUser(updatedOrder.getUser());

            existing.getItems().clear();
            for (CustomerOrderItem item : updatedOrder.getItems()) {
                item.setCustomerOrder(existing);
                Product product = productDao.findById(item.getProduct().getProductId())
                        .orElseThrow(() -> new RuntimeException("Product not found"));
                item.setProduct(product);
                existing.getItems().add(item);
            }

            customerOrderDao.save(existing);
            return ResponseEntity.ok("Order updated successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Failed to update order");
        }
    }

    // ✅ Cancel Order
//    public ResponseEntity<String> cancelOrder(Long orderId) {
//        try {
//            CustomerOrder order = customerOrderDao.findById(orderId)
//                    .orElseThrow(() -> new RuntimeException("Order not found"));
//            order.setCustomerDeliveryStatus(DeliveryStatus.CANCELLED);
//            customerOrderDao.save(order);
//            return ResponseEntity.ok("Order cancelled successfully");
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.internalServerError().body("Failed to cancel order");
//        }
//    }
    
    public ResponseEntity<String> cancelOrder(Long orderId) {
        try {
            CustomerOrder order = customerOrderDao.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            DeliveryStatus currentStatus = order.getCustomerDeliveryStatus();

            if (currentStatus == DeliveryStatus.PENDING) {
                order.setCustomerDeliveryStatus(DeliveryStatus.CANCELLED);
                customerOrderDao.save(order);
                return ResponseEntity.ok("Order cancelled successfully");
            } else if (currentStatus == DeliveryStatus.CANCELLED) {
                return ResponseEntity.badRequest().body("Order is already cancelled");
            } else {
                return ResponseEntity.badRequest().body(
                        "Order cannot be cancelled as it is already " + currentStatus.name().replace("_", " ").toLowerCase()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Failed to cancel order");
        }
    }


    // ✅ Get all orders
//    public ResponseEntity<List<CustomerOrder>> getAllOrders() {
//        return ResponseEntity.ok(customerOrderDao.findAll());
//    }
    public List<CustomerOrderResponse> getAllOrders() {
        List<CustomerOrder> orders = customerOrderDao.findAll();

        return orders.stream().map(order -> {
            CustomerOrderResponse dto = new CustomerOrderResponse();
            dto.setCustomerOrderId(order.getCustomerOrderId());
            dto.setCustomerName(order.getCustomer().getCustomerName());
            dto.setCustomerEmail(order.getCustomer().getCustomerEmail());
            dto.setCustomerNumber(order.getCustomer().getCustomerNumber());
            dto.setCustomerAddress(order.getCustomer().getCustomerAddress());
            dto.setCustomerOrderDate(order.getCustomerOrderDate());
            dto.setCustomerExpDeliveryDate(order.getCustomerExpDeliveryDate());
            dto.setCustomerDeliveryDate(order.getCustomerDeliveryDate());
            dto.setCustomerDeliveryStatus(order.getCustomerDeliveryStatus().name());
            dto.setAmount(order.getAmount());

            if (order.getUser() != null) {
                dto.setUserName(order.getUser().getUserName()); // ✅ only username
            }

            return dto;
        }).collect(Collectors.toList());
    }


    // ✅ Get order by ID
    public ResponseEntity<CustomerOrder> getOrderById(Long orderId) {
        return customerOrderDao.findById(orderId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Get orders by customer name
    public ResponseEntity<List<CustomerOrder>> getOrdersByCustomerName(String customerName) {
        return ResponseEntity.ok(customerOrderDao.findByCustomer_CustomerName(customerName));
    }

    // ✅ Get orders by user ID
    public ResponseEntity<List<CustomerOrder>> getOrdersByUserId(String userId) {
        return ResponseEntity.ok(customerOrderDao.findByUser_UserId(userId));
    }
    
    
  //✅ returning order by orderId 
    @Transactional
    public ResponseEntity<String> returnOrderItem(OrderReturnRequest request) {
        try {
            // 1. Validate order
            CustomerOrder order = customerOrderDao.findById(request.getOrderId())
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            System.out.println("✅ Order found: " + order.getCustomerOrderId());
            order.getItems().forEach(i ->
                    System.out.println("➡ Product in order: " + i.getProduct().getProductId() +
                            " | Qty: " + i.getQuantity()));
            System.out.println("🛠 Request -> productId=" + request.getProductId());

            // 2. Find item inside order
            Optional<CustomerOrderItem> orderItemOpt = order.getItems().stream()
                    .filter(i -> i.getProduct().getProductId()
                            .equals(request.getProductId()))
                    .findFirst();

            if (orderItemOpt.isEmpty()) {
                return ResponseEntity.badRequest().body("Product not found in this order");
            }

            CustomerOrderItem orderItem = orderItemOpt.get();

            // 3. Validate return quantity
            if (request.getQuantity() <= 0 || request.getQuantity() > orderItem.getQuantity()) {
                return ResponseEntity.badRequest().body("Invalid return quantity");
            }

            // 4. Save return record (📌 DO NOT update orderItem quantity)
            ReturnOrderItem returnItem = new ReturnOrderItem();
            returnItem.setCustomerOrderId(order);
            returnItem.setProductId(orderItem.getProduct());
            returnItem.setQuantity(request.getQuantity());
            returnItem.setReason(request.getReason());

            returnOrderItemDao.save(returnItem);

            // ✅ Not touching orderItem quantity anymore
            // customerOrderDao.save(order); // only needed if you modified order itself

            
            if ("Not Liked".equalsIgnoreCase(request.getReason())) {
                Product product = orderItem.getProduct();
                product.setProductQuantity(product.getProductQuantity() + request.getQuantity());
                productDao.save(product);
                return ResponseEntity.ok("Return processed successfully. ✅ Stock updated.");
            }
            
            return ResponseEntity.ok("Return processed successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Failed to process return");
        }
    }


    
}
