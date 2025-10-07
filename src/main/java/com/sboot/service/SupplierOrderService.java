package com.sboot.service;

import com.sboot.dto.SupplierOrderItemRequest;
import com.sboot.dto.SupplierOrderRequest;
import com.sboot.dto.SupplierOrderResponse;
import com.sboot.entity.*;
import com.sboot.entity.SupplierOrderItem;
import com.sboot.Dao.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SupplierOrderService {

    @Autowired
    private SupplierOrderDao supplierOrderDao;

    @Autowired
    private SupplierDao supplierDao;
    
    @Autowired
    private SupplierOrderItemDao supplierOrderItemDao;


    @Autowired
    private UserDao userDao;

    @Autowired
    private RawMaterialDao rawMaterialDao;

    // ✅ 1. Create Supplier Order
//    public SupplierOrder createSupplierOrder(SupplierOrderRequest requestDTO) {
//        Supplier supplier = supplierDao.findById(requestDTO.getSupplierId())
//                .orElseThrow(() -> new RuntimeException("Supplier not found"));
//
//        User user = userDao.findById(requestDTO.getCreatedByUserId())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        SupplierOrder order = new SupplierOrder();
//        order.setSupplier(supplier);
//        order.setUser(user);
//        order.setSupplierOrderDate(requestDTO.getSupplierOrderDate());
//        order.setSupplierExpDeliveryDate(requestDTO.getSupplierExpDeliveryDate());
//        order.setSupplierDeliveryStatus(requestDTO.getSupplierDeliveryStatus());
//        order.setAmount(requestDTO.getAmount());
//
//        List<SupplierOrderItem> orderItems = new ArrayList<>();
//
//        for (SupplierOrderItemRequest itemDTO : requestDTO.getItems()) {
//            RawMaterial rawMaterial = rawMaterialDao.findById(itemDTO.getRawMaterialId())
//                    .orElseThrow(() -> new RuntimeException("Raw material not found"));
//
//            SupplierOrderItem item = new SupplierOrderItem();
//            item.setSupplierOrder(order);
//            item.setRawMaterial(rawMaterial);
//            item.setQuantity(itemDTO.getQuantity());
//            item.setSoiCost(itemDTO.getSoiCost());
//
//            orderItems.add(item);
//        }
//
//        order.setItems(orderItems);
//
//        return supplierOrderDao.save(order);
//    }

    public SupplierOrderResponse createSupplierOrder(SupplierOrderRequest requestDTO) {
        // Fetch Supplier
        Supplier supplier = supplierDao.findById(requestDTO.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        // Fetch User
        User user = userDao.findById(requestDTO.getCreatedByUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Create Order
        SupplierOrder order = new SupplierOrder();
        order.setSupplier(supplier);
        order.setUser(user);
        order.setSupplierOrderDate(requestDTO.getSupplierOrderDate());
        order.setSupplierExpDeliveryDate(requestDTO.getSupplierExpDeliveryDate());
        order.setSupplierDeliveryStatus(requestDTO.getSupplierDeliveryStatus());
        order.setAmount(requestDTO.getAmount());

        // Prepare Order Items
        List<SupplierOrderItem> orderItems = new ArrayList<>();

        for (SupplierOrderItemRequest itemDTO : requestDTO.getItems()) {
            RawMaterial rawMaterial = rawMaterialDao.findById(itemDTO.getRawMaterialId())
                    .orElseThrow(() -> new RuntimeException("Raw material not found"));

            // Optional: Validate if the raw material belongs to the supplier
            if (!rawMaterial.getSupplier().getSupplierId().equals(supplier.getSupplierId())) {
                throw new RuntimeException("Raw material does not belong to the selected supplier");
            }

            SupplierOrderItem item = new SupplierOrderItem();
            item.setSupplierOrder(order); // Set parent order
            item.setRawMaterial(rawMaterial);
            item.setQuantity(itemDTO.getQuantity());
            item.setSoiCost(itemDTO.getSoiCost());

            orderItems.add(item);
        }

        order.setItems(orderItems); // Link items to the order

     //   return supplierOrderDao.save(order);
        SupplierOrder savedOrder = supplierOrderDao.save(order);

        return new SupplierOrderResponse(
                savedOrder.getSupplier().getSupplierId(),
                savedOrder.getSupplier().getSupplierName(),
                savedOrder.getSupplierOrderDate(),
                savedOrder.getSupplierExpDeliveryDate(),
                savedOrder.getSupplierDeliveryStatus(),
                savedOrder.getAmount(),
                savedOrder.getUser().getUserName()
        ); 
       
        
    }



    // ✅ 2. Get Order by Order ID
//    public SupplierOrder getOrderById(Long id) {
//        return supplierOrderDao.findById(id)
//                .orElseThrow(() -> new RuntimeException("Order not found"));
//    }
    
    public SupplierOrderResponse getOrderById(Long id) {
        SupplierOrder order = supplierOrderDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return new SupplierOrderResponse(
                order.getSupplier().getSupplierId(),
                order.getSupplier().getSupplierName(),
                order.getSupplierOrderDate(),
                order.getSupplierExpDeliveryDate(),
                order.getSupplierDeliveryStatus(),
                order.getAmount(),
                order.getUser().getUserName()
        );
    }
    
    
    
    
    

    // ✅ 3. Get Orders by Supplier Name
    public List<SupplierOrder> getOrdersBySupplierName(String supplierName) {
        List<SupplierOrder> allOrders = supplierOrderDao.findAll();
        return allOrders.stream()
                .filter(order -> order.getSupplier().getSupplierName().equalsIgnoreCase(supplierName))
                .collect(Collectors.toList());
    }

    // ✅ 4. Get Orders by User ID
    public List<SupplierOrder> getOrdersByUserId(Long userId) {
        return supplierOrderDao.findAll().stream()
                .filter(order -> order.getUser() != null && order.getUser().getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    // ✅ 5. Get All Orders
    public List<SupplierOrder> getAllOrders() {
        return supplierOrderDao.findAll();
    }

    // ✅ 6. Cancel Order
    public SupplierOrder cancelOrder(Long orderId) {
    	 SupplierOrder order = supplierOrderDao.findById(orderId)
                 .orElseThrow(() -> new RuntimeException("Order not found"));

         order.setSupplierDeliveryStatus("Cancelled");
        return supplierOrderDao.save(order);
    }
}
