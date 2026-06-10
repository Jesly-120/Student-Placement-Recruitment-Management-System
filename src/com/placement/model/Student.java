package com.placement.model;
import com.placement.exception.InvalidInputException;
import com.placement.enums.PlacementStstus;
import java.util.List;


public class Student {
private String studentId;
private String name;
private String department;
private double cgpa;
private List<String> skills;
private String email;
private String phnNumber;
private String password;
private PlacementStstus placementStstus;

public Student(String studentId, String name, String department, double cgpa, List<String> skills, String email, String phnNumber, String password) {
	
	this.studentId = studentId;
	this.name = name;
	this.department = department;
	this.cgpa = cgpa;
	this.skills=skills;
	this.email=email;
	this.phnNumber=phnNumber;
	this.password=password;
	this.placementStstus=PlacementStstus.NOT_PLACED;
	
}

public void validate() {
	if(name==null || name.isBlank())
	{
		throw new InvalidInputException("Name");
		}
	if(cgpa<0.0 || cgpa>10.0) {
		throw new InvalidInputException("CGPA");
	}
	if(email==null || email.isBlank()) {
		throw new InvalidInputException("Email");
	}
	if(phnNumber == null || phnNumber.isBlank()) {
		throw new InvalidInputException("PhoneNumber");
	}
	
}

public String getStudentId() {
	return studentId;
}
public String getName() {
	return name; 
}
public String getDepartment() {
	return department;
	
}
public double getCgpa() {
	return cgpa;
}

public List<String> getSkills() {
	return skills;
}
public String getEmail() {
	return email;
}
public String getPhnNumber() {
	return phnNumber;
}
public String getPassword() {
	return password;
}
public PlacementStstus getPlacementStstus() {
	return placementStstus;
}


public void setStudentId(String studentId) {
	this.studentId=studentId;
}
public void setName(String name) {
	this.name=name;
}
public void setDepartment(String department) {
	this.department=department;
}
public void setCgpa(double cgpa) {
	this.cgpa=cgpa;
}
public void setSkills(List<String> skills) {
	this.skills=skills;
}
public void setEmail(String email) {
	this.email=email;
}
public void setPhnNumber(String phnNumber) {
	this.phnNumber=phnNumber;
}
public void setPassword(String password) {
	this.password=password;
}
public void setPlacementStstus(PlacementStstus s) {
	this.placementStstus=s;
}
}
