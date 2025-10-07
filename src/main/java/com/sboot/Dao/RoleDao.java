package com.sboot.Dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sboot.entity.Role;

public interface RoleDao extends JpaRepository<Role, Long> {
	Optional<Role> findByRoleName(String roleName);
}