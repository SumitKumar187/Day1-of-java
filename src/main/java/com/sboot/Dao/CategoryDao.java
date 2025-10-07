package com.sboot.Dao;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sboot.entity.Category;

public interface CategoryDao extends JpaRepository<Category,Integer>{

	List<Category> getAllCategory();
	
}
