package com.sboot.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;

import com.sboot.entity.User;
import com.sboot.wrapper.UserWrapper;

import jakarta.transaction.Transactional;

public interface UserDao extends JpaRepository<User,String> {

	
	User findByUserEmail(@Param("userEmail") String userEmail);
	
	List<UserWrapper> getAllUser();
	
	@Transactional
	@Modifying
	Integer updateStatus(@Param("userStatus") String userStatus, @Param("userId") String userId);
	
	List<String> getAllAdmin();
	Optional<User> findByUserId(String userId);
	
	//User findByUserEmail(String userEmail);
}
