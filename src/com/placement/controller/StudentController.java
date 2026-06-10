package com.placement.controller;
import java.util.Arrays;
import java.util.List;

import com.placement.exception.InvalidInputException;
import com.placement.exception.PlacementException;
import com.placement.model.Student;
import com.placement.service.ApplicationService;
import com.placement.service.StudentService;
import com.placement.view.StudentView;
public class StudentController {
private final StudentView view;
private final StudentService studentService;
private ApplicationService appService;

private Student loggedInStudent = null;
public StudentController(StudentView view, StudentService ss, ApplicationService as) {
	this.view=view;
	this.studentService=ss;
	this.appService=as;
}

public void run() {
	boolean back = false;
	while(!back) {
		view.showMenu();
		String choice = view.getInput("Choice");
		switch(choice) {
		case "1" -> handleRegister();
		case "2" -> handleLogin();
		case "3" -> handleViewProfile();
		case "4" -> handleApply();
		case "5" -> handleViewApplications();
		case "6" -> handleUpdateProfile();
		case "0" -> back = true;
		default -> view.showMessage("Invalid choice.");
		}
	}
}


private void handleRegister() {
	view.showRegisterForm();
	try {
		String name = view.getInput("Name");
		String dept = view.getInput("Department");
		String cgpaStr = view.getInput("CGPA (0-10)");
		double cgpa   = Double.parseDouble(cgpaStr);
		String skillsStr = view.getInput("comma separated e.g. java, python...");
		List<String> skills = Arrays.asList(skillsStr.split(","));
		String email = view.getInput("Email");
		String phone = view.getInput("Phone Number");
		String pwd= view.getInput("Password");
		
		Student s = new Student(null, name, dept, cgpa, skills, email, phone,pwd);
		studentService.register(s);
		view.showMessage("Registered! your Id: " +s.getStudentId());
	}
	catch(NumberFormatException e) {
		view.showMessage("Error: CGPA must be a number like 8.5");
	}
	catch(PlacementException e) {
		view.showMessage("Error: " + e.getMessage());
	}
	
}


private void handleLogin() {
	try {
		String email = view.getInput("Email");
		String pwd = view.getInput("Password");
		
		loggedInStudent = studentService.login(email, pwd);
		view.showMessage("Welcom, " +loggedInStudent.getName() + "!");
		
	}
	
	catch(PlacementException e) {
		view.showMessage("Error: " + e.getMessage());
	}
}

public void handleViewProfile() {
	if(loggedInStudent == null) {
		view.showMessage("Please LogIn First.");
		return;
	}
	view.showProfile(loggedInStudent);
}


private void handleApply() {
	if (loggedInStudent == null) {
        view.showMessage("Please login first.");
        return;
    }
	 try {
         String sId = view.getInput("Student ID");
         String cId = view.getInput("Company ID");
         appService.apply(sId, cId);
         view.showMessage("Application submitted!");
     } catch (PlacementException e) {
         view.showMessage("Error: " + e.getMessage());
     }
}

public void handleViewApplications() {
	if(loggedInStudent == null) {
		view.showMessage("Please login first.");
		return;
	}
	view.showAppliedCompanies(appService.getByStudentId(loggedInStudent.getStudentId()));
	
}


private void  handleUpdateProfile() {
	if(loggedInStudent == null) {
		view.showMessage("Please login first.");
		return;
	}
	
	try {
		 String name  = view.getInput("New Name (or press Enter to keep)");
         String phone = view.getInput("New Phone (or press Enter to keep)");
         if (!name.isBlank())  loggedInStudent.setName(name);
         if (!phone.isBlank()) loggedInStudent.setPhnNumber(phone);
         studentService.update(loggedInStudent);
         view.showMessage("Profile updated!");
	}
	catch(PlacementException e) {
		  view.showMessage("Error: " + e.getMessage());
	}
}


}
