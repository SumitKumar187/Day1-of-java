package com.sboot.Dao;

import com.sboot.entity.SupplierOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SupplierOrderDao extends JpaRepository<SupplierOrder, Long> {
    List<SupplierOrder> findBySupplier_SupplierName(String supplierName);
    List<SupplierOrder> findByUser_UserId(String userId);
}
