package com.sboot.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sboot.entity.Supplier;

public interface SupplierDao  extends JpaRepository<Supplier,Long> {

}
