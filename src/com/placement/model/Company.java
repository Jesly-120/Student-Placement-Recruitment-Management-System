package com.placement.model;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Company {
private String companyId;
private String companyName;
private String role;
private double salaryPackage;
private double requiredCgpa;
private List<String> requiredSkills;
private LocalDate driveDate;

public Company() {}

public Company( String companyId, String companyName,String role, double salaryPackage, double requiredCgpa, List<String> requiredSkills, LocalDate driveDate){
	this.companyId = companyId;
	this.companyName=companyName;
	this.role=role;
	this.salaryPackage=salaryPackage;
	this.requiredCgpa=requiredCgpa;
	this.requiredSkills=requiredSkills;
	this.driveDate=driveDate;
	
}
public boolean isEligible(Student student) {
	if(student.getCgpa() > this.requiredCgpa) {
		return false;
	}
	return student.getSkills().stream()
			.anyMatch(skill -> requiredSkills.contains(skill));
}




public String getCompanyId() {
	return companyId;
}
public String getCompanyName() {
	return companyName;
}
public String getRole() {
	return role;
}
public double getSalaryPackage(){
	return salaryPackage;
}
public double getRequiredCgpa(){
	return requiredCgpa;
}
public List<String> getRequiredSkills() {
	return requiredSkills;
}
public LocalDate getDriveDate() {
	return driveDate;
}


public void setCompanyId(String v)
{
	companyId = v;
	}
public void setCompanyName(String v){
	companyName = v; 
	}
public void setRole(String v){
	role = v; 
	}
public void setSalaryPackage(double v){
	salaryPackage = v; 
	}
public void setRequiredCgpa(double v){
	requiredCgpa = v;
	}
public void setRequiredSkills(List<String> v){
	requiredSkills = v; 
	}
public void setDriveDate(LocalDate v){
	driveDate = v;
	}


}
