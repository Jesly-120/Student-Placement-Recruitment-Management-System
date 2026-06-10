package com.placement.service;

import java.util.ArrayList;
import java.util.List;

import com.placement.enums.PlacementStstus;
import com.placement.model.Company;
import com.placement.model.Student;
public class AdminService {
private final StudentService studentService;
private final CompanyService companyService;
private final ApplicationService appservice;

private static final String ADMIN_USER = "Jes";
private static final String ADMIN_PASS = "Jesus@123";

public AdminService(StudentService ss, CompanyService cs, ApplicationService as) {
	this.studentService=ss;
	this.companyService=cs;
	this.appservice=as;
}


public boolean authenticate(String username, String password) {
	return ADMIN_USER.equals(username) && ADMIN_PASS.equals(password);
}

public int getTotalStudents() {
	return studentService.getAll().size();
}

public double getPlacementPercentage() {
	int total = getTotalStudents();
	if(total ==0) {
		return 0.0;
	}
	
	long placed =0;
	for (Student s:studentService.getAll()) {
		if(s.getPlacementStstus() == PlacementStstus.PLACED) {
			placed++;
		}
	}
	return(placed*100.0/ total);
}

public List<Student> getSelectedStudents(){
	List<Student> selected = new ArrayList<>();
	for(Student s: studentService.getAll()) {
		if(s.getPlacementStstus() == PlacementStstus.PLACED) {
			selected.add(s);
		}
	}
	return selected;
}

public double getHighestPackage() {
	double max =0.0;
	for(Company c : companyService.getAll()) {
		if(c.getSalaryPackage()>max) {
			max = c.getSalaryPackage();
		}
	}
	return max;
}


public int getTotalCompanies() {
	return companyService.getAll().size();
}
}
