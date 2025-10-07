package com.sboot.JWT;


import java.util.ArrayList;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.sboot.Dao.UserDao;

@Service
public class CustomerUsersDetailsService implements UserDetailsService{

	@Autowired
	UserDao userDao;
	
	private com.sboot.entity.User userDetail;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		userDetail = userDao.findByUserEmail(username);
	// debuging.........
		if (userDetail != null) {
		    System.out.println("Loaded user from DB: " + userDetail.getUserEmail());
		} else {
		    System.out.println("User not found in DB for: " + username);
		}
	//..................	
		if(!Objects.isNull(userDetail))
		return new User(userDetail.getUserEmail(),userDetail.getUserPassword(),new ArrayList<>());
		else
			throw new UsernameNotFoundException("User not found");
	}
	
	public com.sboot.entity.User getUserDetail(){
		return userDetail;
	}
	
	
}
