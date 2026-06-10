package com.placement.view;

import java.util.List;
import java.util.Scanner;

import com.placement.model.JobApplication;
import com.placement.model.Student;
public class StudentView {
private final Scanner sc = new Scanner(System.in);

public void showMenu() {
	System.out.println("\n --------------------------------");
	System.out.println("   SUDENT POERTAL   ");
	System.out.println("\n --------------------------------");
	System.out.println("1. Register ");
	System.out.println("2. LogIn ");
	System.out.println("3. View My Profile ");
	System.out.println("4. Apply to Company ");
	System.out.println("5. View My Applications ");
	System.out.println("6. Update Profile ");
	System.out.println("0. Back to Main Menu");
}

public void showRegisterForm() {
	System.out.println("\n---Student Registration---");
}

public void showProfile(Student s) {
	System.out.println("\n--- My Profile ---");
	System.out.println("ID               : "+s.getStudentId());
	System.out.println("Name             : "+s.getName());
	System.out.println("Department       : "+s.getDepartment());
	System.out.println("CGPA             : "+s.getCgpa());
	System.out.println("Skills           : "+s.getSkills());
	System.out.println("Email            : "+s.getEmail());
	System.out.println("Phone            : "+s.getPhnNumber());
	System.out.println("Placement Status : "+s.getPlacementStstus());
}

public void showAppliedCompanies(List<JobApplication> apps) {
	if (apps.isEmpty()) {
		System.out.println("No applications yet.");
		return;
	}
	System.out.println("\n --- My Applications ---");
	for(JobApplication app: apps) {
		System.out.println("App ID : "+app.getApplicationId()+ " | Company : " +app.getCompanyId()+ " | Status " +app.getStatus());
	}
}

public void showMessage(String message) {
	System.out.println("[INFO]" +message);
}

public String getInput(String prompt) {
	System.out.println(prompt + ": ");
	return sc.nextLine().trim();
}
}
