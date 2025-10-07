package com.sboot.Dao;


import org.springframework.data.jpa.repository.JpaRepository;

import com.sboot.entity.Address;

public interface AddressDao extends JpaRepository<Address, Long> {}

