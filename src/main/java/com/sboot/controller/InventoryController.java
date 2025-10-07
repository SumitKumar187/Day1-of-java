//package com.sboot.controller;
//
//import com.sboot.JWT.CustomerUsersDetailsService;
//import com.sboot.entity.Product;
//import com.sboot.service.InventoryService;
//import com.sboot.utils.EmailUtil;
//
//import jakarta.mail.MessagingException;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.web.bind.annotation.*;
//
//import java.io.IOException;
//import java.util.List;
//
//@CrossOrigin(origins = "http://localhost:4200")
//@RestController
//@RequestMapping("/inventory")
//public class InventoryController {
//
//    @Autowired
//    private InventoryService inventoryService;
//    
//    @Autowired
//    EmailUtil emailUtil;
//
//    // 1. Get all products with stock levels
//    @GetMapping("/all")
//    public ResponseEntity<List<Product>> getAllProducts() {
//        return ResponseEntity.ok(inventoryService.getAllProducts());
//    }
//    
//
//    // 2. Check product inventory and auto-produce if below threshold
//    @PutMapping("/check/{productId}")
//    public ResponseEntity<String> checkAndProduce(@PathVariable Integer productId) {
//        return ResponseEntity.ok(inventoryService.checkInventoryAndProduce(productId));
//    }
//
//    // 3. Check production status
//    @GetMapping("/status/{productId}")
//    public ResponseEntity<String> getProductionStatus(@PathVariable Integer productId) {
//        return ResponseEntity.ok(inventoryService.getProductionStatus(productId));
//    }
//    
//    // ✅ API 1: List products below threshold
//    @GetMapping("/low-stock")
//    public ResponseEntity<List<Product>> getLowStockProducts() {
//        return ResponseEntity.ok(inventoryService.getLowStockProducts());
//    }
//
//    // ✅ API 2: Send email alerts to inventory manager
//    @PostMapping("/send-alerts")
//    public ResponseEntity<String> sendLowStockAlerts() throws MessagingException {
//        List<Product> lowStockProducts = inventoryService.getLowStockProducts();
//        
//        if (lowStockProducts.isEmpty()) {
//            return ResponseEntity.ok("✅ All products are above threshold. No alerts sent.");
//        }
//
//        List<String> productNames = lowStockProducts.stream()
//                .map(p -> p.getProductName() + " (Qty: " + p.getProductQuantity() + ", Threshold: " + p.getThreshold() + ")")
//                .toList();
//
//        emailUtil.sendInventoryAlert("manager@example.com", productNames);
//
//        return ResponseEntity.ok("⚠️ Inventory alert email sent to manager.");
//    }
//
//
// // 📊 API 3: Generate and download stock report
//    @GetMapping("/report")
//    public ResponseEntity<byte[]> downloadStockReport() throws IOException {
//        byte[] report = inventoryService.generateStockReportExcel();
//
//        return ResponseEntity.ok()
//                .header("Content-Disposition", "attachment; filename=stock_report.xlsx")
//                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
//                .body(report);
//    }
//
//    
// //send report to email...
//    @GetMapping("/send-report")
//    public ResponseEntity<String> sendReportToLoggedInUser() throws Exception {
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        CustomerUsersDetailsService userDetails = (CustomerUsersDetailsService) auth.getPrincipal();
//        String email = auth.getName(); // assuming username = email
//
//        byte[] report = inventoryService.generateStockReportExcel(); // or PDF
//        emailUtil.sendStockReport(email, report, "stock_report.xlsx");
//
//        return ResponseEntity.ok("Report sent to " + email);
//    }
//    
//    
//}

package com.sboot.controller;

import com.sboot.JWT.CustomerUsersDetailsService;
import com.sboot.dto.InventoryProductDTO;
import com.sboot.service.InventoryService;
import com.sboot.utils.EmailUtil;

import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private EmailUtil emailUtil;

    // 1. Get all products with stock levels
    @GetMapping("/all")
    public ResponseEntity<List<InventoryProductDTO>> getAllProducts() {
        return ResponseEntity.ok(inventoryService.getAllProducts());
    }

    // 2. Check product inventory and auto-produce if below threshold
    @PutMapping("/check/{productId}")
    public ResponseEntity<String> checkAndProduce(@PathVariable Integer productId) {
        return ResponseEntity.ok(inventoryService.checkInventoryAndProduce(productId));
    }

    // 3. Check production status
    @GetMapping("/status/{productId}")
    public ResponseEntity<String> getProductionStatus(@PathVariable Integer productId) {
        return ResponseEntity.ok(inventoryService.getProductionStatus(productId));
    }

    // ✅ API 1: List products below threshold
    @GetMapping("/low-stock")
    public ResponseEntity<List<InventoryProductDTO>> getLowStockProducts() {
        return ResponseEntity.ok(inventoryService.getLowStockProducts());
    }

    // ✅ API 2: Send email alerts to inventory manager
    @PostMapping("/send-alerts")
    public ResponseEntity<String> sendLowStockAlerts() throws MessagingException {
        List<InventoryProductDTO> lowStockProducts = inventoryService.getLowStockProducts();

        if (lowStockProducts.isEmpty()) {
            return ResponseEntity.ok("✅ All products are above threshold. No alerts sent.");
        }

        List<String> productNames = lowStockProducts.stream()
                .map(p -> p.getProductName() + " (Qty: " + p.getProductQuantity() + ", Threshold: " + p.getThreshold() + ")")
                .toList();

        emailUtil.sendInventoryAlert("manager@example.com", productNames);

        return ResponseEntity.ok("⚠️ Inventory alert email sent to manager.");
    }

    // 📊 API 3: Generate and download stock report
    @GetMapping("/report")
    public ResponseEntity<byte[]> downloadStockReport() throws IOException {
        byte[] report = inventoryService.generateStockReportExcel();

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=stock_report.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(report);
    }

    // 📧 Send stock report to logged-in user
    @GetMapping("/send-report")
    public ResponseEntity<String> sendReportToLoggedInUser() throws Exception {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomerUsersDetailsService userDetails = (CustomerUsersDetailsService) auth.getPrincipal();
        String email = auth.getName(); // assuming username = email

        byte[] report = inventoryService.generateStockReportExcel();
        emailUtil.sendStockReport(email, report, "stock_report.xlsx");

        return ResponseEntity.ok("Report sent to " + email);
    }
}

