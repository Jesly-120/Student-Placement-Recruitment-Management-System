package com.placement.view;

import java.util.Collection;
import java.util.List;
import java.util.Scanner;

import com.placement.model.Company;
import com.placement.model.Student;
public class CompanyView {
	private final Scanner sc = new Scanner(System.in);

	public void showMenu() {
		System.out.println("\n --------------------------------");
		System.out.println("   COMPANY MANAGEMENT   ");
		System.out.println("\n --------------------------------");
		System.out.println("1. Add Company ");
		System.out.println("2. View All Companies ");
		System.out.println("3. Update Company ");
		System.out.println("4. Delete Company ");
		System.out.println("5. View EligibleStudents ");
		System.out.println("6. Sort Companies by Package ");
		System.out.println("0. Back to Main Menu");
	}
	
	public void showCompanyList(Collection<Company> companies) {
		if (companies.isEmpty()) {
			System.out.println("No Companies Added yet.");
			return;
		}
		
		System.out.println("\n--- Company List ---");
		for(Company c : companies) {
			System.out.println("ID            : " +c.getCompanyId());
			System.out.println("Name          : " +c.getCompanyName());
			System.out.println("Role          : " +c.getRole());
			System.out.println("Package       : " +c.getSalaryPackage());
			System.out.println("Required CGPA : " +c.getRequiredCgpa());
			System.out.println("Skills        : " +c.getRequiredSkills());
			System.out.println("-----------------------------------");
		}
	}
	
	public void showEligibleStudents(List<Student> students) {
		if(students.isEmpty()) {
			System.out.println("No Eligible Students Found");
			return;
		}
		System.out.println("\n ---- Eligible Students ----");
		for(Student s : students) {
			System.out.println(s.getName() + " | " + s.getDepartment() + " | CGPA " +s.getCgpa() + " | " + s.getSkills());
		}
	}
	
	public void showMessage(String message) {
		System.out.println("[INFO] "+message);
	}
	
	public String getInput(String prompt) {
		System.out.println(prompt + ": ");
		return sc.nextLine().trim();
	}
}
