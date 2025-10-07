package com.sboot.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sboot.Dao.BillDao;
import com.sboot.Dao.CategoryDao;
import com.sboot.Dao.ProductDao;

@Service
public class DashboardService {

	@Autowired
	CategoryDao categoryDao;
	
	@Autowired
	ProductDao productDao;
	
	@Autowired
	BillDao billDao;
	
	
	public ResponseEntity<Map<String, Object>> getCount(){
		Map<String, Object> map = new HashMap<>();
		map.put("Category", categoryDao.count());
		map.put("Product",productDao.count());
		map.put("Bill",billDao.count());
		return new ResponseEntity<>(map,HttpStatus.OK);
	}
	
	
}
