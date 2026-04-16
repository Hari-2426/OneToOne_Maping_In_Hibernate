package com.test;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User {
	
	
	@Id
	private int userId;
	public Aadhar getAadhar() {
		return aadhar;
	}
	public void setAadhar(Aadhar aadhar) {
		this.aadhar = aadhar;
	}
	private String userName;
	private long mobileNum;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="aadhar_id")
	Aadhar aadhar;
	
	
	public User(int userId, String userName, long mobileNum, Aadhar aadhar) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.mobileNum = mobileNum;
		this.aadhar = aadhar;
	}
	public User() {
		super();
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	@Override
	public String toString() {
		return "User [userId=" + userId + ", userName=" + userName + ", mobileNum=" + mobileNum + "]";
	}
	public User(int userId, String userName, long mobileNum) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.mobileNum = mobileNum;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public long getMobileNum() {
		return mobileNum;
	}
	public void setMobileNum(long mobileNum) {
		this.mobileNum = mobileNum;
	}
	

}
