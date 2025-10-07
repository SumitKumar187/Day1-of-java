package com.sboot.wrapper;

public class UserWrapper {

	private String userId;
	private String userName;
	private String userEmail;
	private String userMobile;
	private String userStatus;
	private String userRole;
	
//...............................	
	public UserWrapper() {
		super();
		// TODO Auto-generated constructor stub
	}

public String getUserRole() {
		return userRole;
	}

	public void setUserRole(String userRole) {
		this.userRole = userRole;
	}

	//..............................
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}


	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}


	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}


	public String getUserMobile() {
		return userMobile;
	}
	public void setUserMobile(String userMobile) {
		this.userMobile = userMobile;
	}


	public String getUserStatus() {
		return userStatus;
	}
	public void setUserStatus(String userStatus) {
		this.userStatus = userStatus;
	}

	public UserWrapper(String userId, String userName, String userEmail, String userMobile, String userRole,String userStatus) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.userEmail = userEmail;
		this.userMobile = userMobile;
		this.userRole = userRole;
		this.userStatus = userStatus;
	}

	
	
}
