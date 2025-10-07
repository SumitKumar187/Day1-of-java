package com.sboot.Dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sboot.entity.Customer;

public interface CustomerDao extends JpaRepository<Customer,Long>{

	Optional<Customer> findByCustomerName(String customerName);

}
