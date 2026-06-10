package com.placement.model;

public class Admin {
private String adminId;
private String userName;
private String password;

public Admin(String adminId, String userName, String password) {
	this.adminId=adminId;
	this.userName=userName;
	this.password=password;
	}

public String getAdminId() {
	return adminId;
}
public String getUserName() {
	return userName;
}
public String getPassword() {
	return password;
}

public void setAdminId(String v) {
	adminId=v;
}
public void setUserName(String v) {
	userName=v;
}
public void setPassword(String v) {
	password=v;
}
}
