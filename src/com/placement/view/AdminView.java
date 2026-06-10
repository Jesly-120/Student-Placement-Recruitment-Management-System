package com.placement.view;
import java.util.List;
import java.util.Scanner;

import com.placement.model.Student;

public class AdminView {
private final Scanner sc = new Scanner(System.in);

public void showLoginPrompt() {
	System.out.println("\n --- Admin Login ---");
}

public void showMenu() {
	System.out.println("\n ----------------------");
	System.out.println("   ADMIN DASHBOARD   ");
	System.out.println("\n ----------------------");
	System.out.println("1. View dashboard Statistics ");
	System.out.println("2. View All Students ");
	System.out.println("3. View Selected Students");
	System.out.println("4. Generate PlacementReport ");
	System.out.println("5. Department-wise Report ");
	System.out.println("6. Company Hiring Report ");
	System.out.println("7. Export Report to File ");
	System.out.println("0. LogOut");
}

public void showDashboard(int totalStudents, int totalCompanies, double placementPercentage, double highestPkg, int selectedCount) {
	System.out.println("\n ----DASHBOARD ---");
	System.out.println("Total Students : "+totalStudents);
	System.out.println("Total Companies : "+totalCompanies);
	System.out.println("Placement % : %.2f%%\n "+placementPercentage);
	System.out.println("Highest Package : " +highestPkg + "LAP");
	System.out.println("Selected Students : "+selectedCount);
	System.out.println("-----------------------");
}

public void showSelectedStudents(List<Student> students) {
	if(students.isEmpty()) {
		System.out.println("No Students Selected Yet.");
		return;
	}
	
	System.out.println("\n --- Selected Students ---");
	for(Student s: students) {
		System.out.println(s.getName()+ " | "+s.getDepartment() + " | CGPA: " +s.getCgpa());
	}
}

public void showReort(String report) {
	System.out.println(report);
}

public void showMessage(String message) {
	System.out.println("[INFO] " +message);
}

public String getInput(String prompt) {
	System.out.println(prompt + ": ");
	return sc.nextLine().trim();
}
}
