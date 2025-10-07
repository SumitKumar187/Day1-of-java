//package com.sboot.service;
//
//
//import com.sboot.Dao.ProductDao;
//import com.sboot.entity.Product;
//import com.sboot.entity.ProductionStatus;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//import java.io.ByteArrayOutputStream;
//import java.io.IOException;
//import java.nio.charset.StandardCharsets;
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//public class InventoryService {
//
//    @Autowired
//    private ProductDao productDao;
//
//    // Fetch all products with current stock
//    public List<Product> getAllProducts() {
//        return productDao.findAll();
//    }
//
//    // Check and trigger production if needed
//    public String checkInventoryAndProduce(Integer productId) {
//        Product product = productDao.findById(productId)
//                .orElseThrow(() -> new RuntimeException("Product not found"));
//
//        if (product.getProductQuantity() < product.getThreshold()) {
//            product.setProductionStatus(ProductionStatus.IN_PROGRESS);
//
//            // Calculate production quantity
//            int produceQty = product.getMaxQuantity() - product.getProductQuantity();
//
//            // Simulate production (in real system, async job / message queue)
//            product.setProductQuantity(product.getProductQuantity() + produceQty);
//            product.setProductionStatus(ProductionStatus.COMPLETED);
//
//            productDao.save(product);
//
//            return "⚠️ Low stock detected! Production started. Produced " + produceQty + " units. ✅";
//        } else {
//            return "✅ Inventory level is sufficient. No production needed.";
//        }
//    }
//
//    // Check production status
//    public String getProductionStatus(Integer productId) {
//        Product product = productDao.findById(productId)
//                .orElseThrow(() -> new RuntimeException("Product not found"));
//
//        return "Production Status for " + product.getProductName() + ": " + product.getProductionStatus();
//    }
//    
//    
// // ✅ Get all products below threshold
//    public List<Product> getLowStockProducts() {
//        return productDao.findAll()
//                .stream()
//                .filter(p -> p.getProductQuantity() < p.getThreshold())
//                .collect(Collectors.toList());
//    }
//    
//    //method to generate report....
//    
////    public byte[] generateStockReport() {
////        List<Product> products = productDao.findAll();
////
////        StringBuilder report = new StringBuilder();
////        report.append("Product Name, Quantity, Threshold, Status\n");
////
////        for (Product product : products) {
////            String status;
////            if (product.getProductQuantity() <= product.getThreshold()) {
////                status = "⚠️ LOW STOCK";
////            } else {
////                status = "✅ OK";
////            }
////
////            report.append(product.getProductName())
////                  .append(", ")
////                  .append(product.getProductQuantity())
////                  .append(", ")
////                  .append(product.getThreshold())
////                  .append(", ")
////                  .append(status)
////                  .append("\n");
////        }
////
////        return report.toString().getBytes(StandardCharsets.UTF_8);
////    }
//
//    public byte[] generateStockReportExcel() throws IOException {
//        List<Product> products = productDao.findAll();
//
//        Workbook workbook = new XSSFWorkbook();
//        Sheet sheet = workbook.createSheet("Stock Report");
//
//        // Create header row
//        Row header = sheet.createRow(0);
//        String[] columns = {"Product Name", "Quantity", "Threshold", "Status"};
//        for (int i = 0; i < columns.length; i++) {
//            Cell cell = header.createCell(i);
//            cell.setCellValue(columns[i]);
//        }
//
//        // Styles for statuses
//        CellStyle okStyle = workbook.createCellStyle();
//        Font okFont = workbook.createFont();
//        okFont.setColor(IndexedColors.GREEN.getIndex());
//        okStyle.setFont(okFont);
//
//        CellStyle lowStyle = workbook.createCellStyle();
//        Font lowFont = workbook.createFont();
//        lowFont.setColor(IndexedColors.RED.getIndex());
//        lowStyle.setFont(lowFont);
//
//        CellStyle warnStyle = workbook.createCellStyle();
//        Font warnFont = workbook.createFont();
//        warnFont.setColor(IndexedColors.ORANGE.getIndex());
//        warnStyle.setFont(warnFont);
//
//        int rowIdx = 1;
//        for (Product product : products) {
//            Row row = sheet.createRow(rowIdx++);
//
//            row.createCell(0).setCellValue(product.getProductName());
//            row.createCell(1).setCellValue(product.getProductQuantity());
//            row.createCell(2).setCellValue(product.getThreshold());
//
//            String status;
//            Cell statusCell = row.createCell(3);
//            if (product.getProductQuantity() < product.getThreshold()) {
//                status = "LOW STOCK";
//                statusCell.setCellStyle(lowStyle);
//            } else if (product.getProductQuantity().equals(product.getThreshold())) {
//                status = "JUST ENOUGH";
//                statusCell.setCellStyle(warnStyle);
//            } else {
//                status = "OK";
//                statusCell.setCellStyle(okStyle);
//            }
//            statusCell.setCellValue(status);
//        }
//
//        ByteArrayOutputStream out = new ByteArrayOutputStream();
//        workbook.write(out);
//        workbook.close();
//        return out.toByteArray();
//    }
//    
//}
//


package com.sboot.service;

import com.sboot.Dao.ProductDao;
import com.sboot.dto.InventoryProductDTO;
import com.sboot.entity.Product;
import com.sboot.entity.ProductionStatus;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryService {

    @Autowired
    private ProductDao productDao;

    // Convert Product -> DTO
    private InventoryProductDTO toDTO(Product p) {
        return new InventoryProductDTO(
                p.getProductId(),
                p.getProductName(),
                (p.getCategory() != null ? p.getCategory().getCategoryName() : "N/A"),
                p.getProductQuantity(),
                p.getThreshold()
        );
    }

    // Fetch all products with current stock
    public List<InventoryProductDTO> getAllProducts() {
        return productDao.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Check and trigger production if needed
    public String checkInventoryAndProduce(Integer productId) {
        Product product = productDao.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getProductQuantity() < product.getThreshold()) {
            product.setProductionStatus(ProductionStatus.IN_PROGRESS);

            int produceQty = product.getMaxQuantity() - product.getProductQuantity();
            product.setProductQuantity(product.getProductQuantity() + produceQty);
            product.setProductionStatus(ProductionStatus.COMPLETED);

            productDao.save(product);

            return "⚠️ Low stock detected! Production started. Produced " + produceQty + " units. ✅";
        } else {
            return "✅ Inventory level is sufficient. No production needed.";
        }
    }

    // Check production status
    public String getProductionStatus(Integer productId) {
        Product product = productDao.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return "Production Status for " + product.getProductName() + ": " + product.getProductionStatus();
    }

    // ✅ Get all products below threshold
    public List<InventoryProductDTO> getLowStockProducts() {
        return productDao.findAll().stream()
                .filter(p -> p.getProductQuantity() < p.getThreshold())
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Generate Excel Stock Report
    public byte[] generateStockReportExcel() throws IOException {
        List<Product> products = productDao.findAll();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Stock Report");

        // Header
        Row header = sheet.createRow(0);
        String[] columns = {"Product Name", "Quantity", "Threshold", "Status"};
        for (int i = 0; i < columns.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(columns[i]);
        }

        // Styles
        CellStyle okStyle = workbook.createCellStyle();
        Font okFont = workbook.createFont();
        okFont.setColor(IndexedColors.GREEN.getIndex());
        okStyle.setFont(okFont);

        CellStyle lowStyle = workbook.createCellStyle();
        Font lowFont = workbook.createFont();
        lowFont.setColor(IndexedColors.RED.getIndex());
        lowStyle.setFont(lowFont);

        CellStyle warnStyle = workbook.createCellStyle();
        Font warnFont = workbook.createFont();
        warnFont.setColor(IndexedColors.ORANGE.getIndex());
        warnStyle.setFont(warnFont);

        int rowIdx = 1;
        for (Product product : products) {
            Row row = sheet.createRow(rowIdx++);

            row.createCell(0).setCellValue(product.getProductName());
            row.createCell(1).setCellValue(product.getProductQuantity());
            row.createCell(2).setCellValue(product.getThreshold());

            String status;
            Cell statusCell = row.createCell(3);
            if (product.getProductQuantity() < product.getThreshold()) {
                status = "LOW STOCK";
                statusCell.setCellStyle(lowStyle);
            } else if (product.getProductQuantity().equals(product.getThreshold())) {
                status = "JUST ENOUGH";
                statusCell.setCellStyle(warnStyle);
            } else {
                status = "OK";
                statusCell.setCellStyle(okStyle);
            }
            statusCell.setCellValue(status);
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();
        return out.toByteArray();
    }
}

