package com.sboot.controller;

import com.sboot.dto.SupplierOrderRequest;
import com.sboot.dto.SupplierOrderResponse;
import com.sboot.entity.SupplierOrder;
import com.sboot.service.SupplierOrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/supplier")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService supplierOrderService;

    // ✅ 1. Create Order
    @PostMapping("/create")
    public ResponseEntity<SupplierOrderResponse> createOrder(@RequestBody SupplierOrderRequest requestDTO) {
        return ResponseEntity.ok(supplierOrderService.createSupplierOrder(requestDTO));
    }

    // ✅ 2. Get Order by ID
    @GetMapping("/{id}")
    public ResponseEntity<SupplierOrderResponse> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(supplierOrderService.getOrderById(id));
    }

    // ✅ 3. Get Orders by Supplier Name
    @GetMapping("/{name}")
    public ResponseEntity<List<SupplierOrder>> getOrdersBySupplierName(@PathVariable String name) {
        return ResponseEntity.ok(supplierOrderService.getOrdersBySupplierName(name));
    }

    // ✅ 4. Get Orders by User ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SupplierOrder>> getOrdersByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(supplierOrderService.getOrdersByUserId(userId));
    }

    // ✅ 5. Get All Orders
    @GetMapping
    public ResponseEntity<List<SupplierOrder>> getAllOrders() {
        return ResponseEntity.ok(supplierOrderService.getAllOrders());
    }

    // ✅ 6. Cancel Order
    @PutMapping("/cancel/{id}")
    public ResponseEntity<SupplierOrder> cancelOrder(@PathVariable Long id) {
        return ResponseEntity.ok(supplierOrderService.cancelOrder(id));
    }
}
