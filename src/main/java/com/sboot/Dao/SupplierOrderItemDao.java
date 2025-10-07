package com.sboot.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sboot.entity.SupplierOrderItem;

public interface SupplierOrderItemDao extends JpaRepository<SupplierOrderItem, Long> {
}
