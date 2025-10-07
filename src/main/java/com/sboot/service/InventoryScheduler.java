package com.sboot.service;

import com.sboot.Dao.ProductDao;
import com.sboot.entity.Product;
import com.sboot.entity.ProductionStatus;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
public class InventoryScheduler {

    @Autowired
    private ProductDao productDao;

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    // Runs every minute (adjust cron as needed)
    @Scheduled(fixedRate = 60000)
    @Transactional
    public void checkAndProduceStock() {
        List<Product> products = productDao.findAll();

        for (Product product : products) {
            if (product.getProductQuantity() < product.getThreshold()
                    && product.getProductionStatus() == ProductionStatus.IDLE) {

                // 🚀 Start Production
                product.setProductionStatus(ProductionStatus.IN_PROGRESS);
                productDao.saveAndFlush(product);

                System.out.println("⚙️ Production started for: " + product.getProductName());

                
                
                //.......................
             // Run async with a scheduler instead of raw Thread
                scheduler.schedule(() -> {
                    Product freshProduct = productDao.findById(product.getProductId())
                            .orElseThrow();

                    freshProduct.setProductQuantity(
                            Math.min(freshProduct.getProductQuantity() + freshProduct.getThreshold(),
                                    freshProduct.getMaxQuantity())
                    );
                    freshProduct.setProductionStatus(ProductionStatus.COMPLETED);
                    productDao.saveAndFlush(freshProduct);

                    freshProduct.setProductionStatus(ProductionStatus.IDLE);
                    productDao.saveAndFlush(freshProduct);

                    System.out.println("Cycle done for " + freshProduct.getProductName() +
                            " → New Quantity: " + freshProduct.getProductQuantity());
                }, 2, TimeUnit.MINUTES);
                //........................
//                // ⏳ Schedule stock update after 5 minutes
//                scheduler.schedule(() -> {
//                    //product.setProductQuantity(product.getMaxQuantity());
//                	product.setProductQuantity(Math.min(product.getProductQuantity() + product.getThreshold(), product.getMaxQuantity()));
//                	product.setProductionStatus(ProductionStatus.IDLE);
//                    productDao.save(product);
//
//                    System.out.println("✅ Stock replenished for " + product.getProductName() +
//                            " | Quantity = " + product.getMaxQuantity());
//                }, 5, TimeUnit.MINUTES);
             // Step 2: Simulate production completion after some delay
//                new Thread(() -> {
//                    try {
//                        Thread.sleep(2 * 60 * 1000); // simulate 2 minutes production
//                    } catch (InterruptedException e) {
//                        Thread.currentThread().interrupt();
//                    }
//
//                    // Complete production
//                    product.setProductQuantity(
//                        Math.min(product.getProductQuantity() + product.getThreshold(), product.getMaxQuantity())
//                    );
//                    product.setProductionStatus(ProductionStatus.COMPLETED);
//                    productDao.saveAndFlush(product);
//
//                    System.out.println("✅ Production completed for: " + product.getProductName());
//
//                    // Reset back to IDLE
//                    product.setProductionStatus(ProductionStatus.IDLE);
//                    productDao.saveAndFlush(product);
//                   // System.out.println("🔄 Status reset to IDLE for: " + product.getProductName());
//                    System.out.println("Cycle done for " + product.getProductName() +
//                            " → New Quantity: " + product.getProductQuantity());
//                }).start();
            }
        }
    }
}
