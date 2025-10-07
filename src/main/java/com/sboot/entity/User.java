package com.sboot.entity;

import java.io.*;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;




@NamedQuery(name = "User.findByEmailId",query="select u from User u where u.userEmail=:userEmail")
@NamedQuery(name = "User.getAllUser", query="select new com.sboot.wrapper.UserWrapper(u.userId, u.userName,u.userEmail, u.userMobile,u.userRole.roleName ,u.userStatus) from User u")  //where u.userRole.roleName='user'"
@NamedQuery(name = "User.updateStatus", query="update User u set u.userStatus=:userStatus where u.userId=:userId ")
@NamedQuery(name = "User.getAllAdmin", query="select new com.sboot.wrapper.UserWrapper(u.userId, u.userName,u.userEmail, u.userMobile,u.userRole.roleName ,u.userStatus) from User u") //where u.userRole.roleName='admin'



@Entity
@Table(name="Users")
public class User implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq")
//    @SequenceGenerator(name = "user_seq", sequenceName = "user_seq", allocationSize = 1)
	@Column(name = "USERID")
	private String userId;
	
	@Column(name = "USERNAME")
	private String userName;
	
	@Column(name = "USERMOBILE")
	private String userMobile;

	@Column(name = "USEREMAIL")
	private String userEmail;
	
	@Column(name = "USERPASSWORD")
	private String userPassword;
	
	@Column(name = "STATUS")
	private String userStatus;
	
	@Column(name = "USERPROFILEIMG")
	private String userProfileImg;
	
	@ManyToOne
	@JoinColumn(name="userRole")
	private Role userRole;
	
	@ManyToOne
    @JoinColumn(name = "USERADDRESSID", referencedColumnName = "ADDRESSID")
    private Address address;

    
    
    @Column(name = "FAILED_LOGIN_ATTEMPTS", nullable = false,columnDefinition = "INT DEFAULT 0")
    private Integer failedLoginAttempts = 0;

    @Column(name = "ACCOUNT_LOCKED_AT")
    private LocalDateTime accountLockedAt;

    @Column(name = "LAST_LOGIN_AT")
    private LocalDateTime lastLoginAt;

    @Column(name = "SESSION_EXPIRES_AT")
    private LocalDateTime sessionExpiresAt;

    
    
    @Column(name="MUST_RESET")
    private Boolean mustReset;
    



	
 //...............
    
    
    
    public User() {
		super();
		// TODO Auto-generated constructor stub
	}



public User(String userId, String userName, String userMobile, String userEmail, String userPassword,
		String userStatus, String userProfileImg, Role userRole, Integer failedLoginAttempts,
		LocalDateTime accountLockedAt, LocalDateTime lastLoginAt, LocalDateTime sessionExpiresAt, Boolean mustReset) {
	// Address address,...this to be added above
	super();
	this.userId = userId;
	this.userName = userName;
	this.userMobile = userMobile;
	this.userEmail = userEmail;
	this.userPassword = userPassword;
	this.userStatus = userStatus;
	this.userProfileImg = userProfileImg;
	this.userRole = userRole;
	this.address = address;
	this.failedLoginAttempts = failedLoginAttempts;
	this.accountLockedAt = accountLockedAt;
	this.lastLoginAt = lastLoginAt;
	this.sessionExpiresAt = sessionExpiresAt;
	this.mustReset = mustReset;
}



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



public String getUserMobile() {
	return userMobile;
}
public void setUserMobile(String userMobile) {
	this.userMobile = userMobile;
}



public String getUserEmail() {
	return userEmail;
}
public void setUserEmail(String userEmail) {
	this.userEmail = userEmail;
}



public String getUserPassword() {
	return userPassword;
}
public void setUserPassword(String userPassword) {
	this.userPassword = userPassword;
}



public String getUserStatus() {
	return userStatus;
}
public void setUserStatus(String userStatus) {
	this.userStatus = userStatus;
}



public String getUserProfileImg() {
	return userProfileImg;
}
public void setUserProfileImg(String userProfileImg) {
	this.userProfileImg = userProfileImg;
}



public Role getUserRole() {
	return userRole;
}
public void setUserRole(Role userRole) {
	this.userRole = userRole;
}



public Address getAddress() {
	return address;
}
public void setAddress(Address address) {
	this.address = address;
}



public Integer getFailedLoginAttempts() {
	return failedLoginAttempts;
}
public void setFailedLoginAttempts(Integer failedLoginAttempts) {
	this.failedLoginAttempts = failedLoginAttempts;
}



public LocalDateTime getAccountLockedAt() {
	return accountLockedAt;
}
public void setAccountLockedAt(LocalDateTime accountLockedAt) {
	this.accountLockedAt = accountLockedAt;
}



public LocalDateTime getLastLoginAt() {
	return lastLoginAt;
}
public void setLastLoginAt(LocalDateTime lastLoginAt) {
	this.lastLoginAt = lastLoginAt;
}



public LocalDateTime getSessionExpiresAt() {
	return sessionExpiresAt;
}
public void setSessionExpiresAt(LocalDateTime sessionExpiresAt) {
	this.sessionExpiresAt = sessionExpiresAt;
}



public Boolean getMustReset() {
	return mustReset;
}
public void setMustReset(Boolean mustReset) {
	this.mustReset = mustReset;
}
    
    
    
    
    
    
    
	
}
