package com.test;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Aadhar {
	
	@Id
	private long aadharId;
	private String fatherName;
	
	@OneToOne(mappedBy = "aadhar")
	User user;
	
	
	
	public Aadhar(long aadharId, String fatherName, User user) {
		super();
		this.aadharId = aadharId;
		this.fatherName = fatherName;
		this.user = user;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Aadhar() {
		super();
	}
	public Aadhar(long aadharId, String fatherName) {
		super();
		this.aadharId = aadharId;
		this.fatherName = fatherName;
	}
	public long getAadharId() {
		return aadharId;
	}
	public void setAadharId(long aadharId) {
		this.aadharId = aadharId;
	}
	public String getFatherName() {
		return fatherName;
	}
	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}
	
	
	@Override
	public String toString() {
		return "Aadhar [aadharId=" + aadharId + ", fatherName=" + fatherName + "]";
	}

}
