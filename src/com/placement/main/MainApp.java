package com.placement.main;

import com.placement.controller.*;
import com.placement.service.*;
import com.placement.view.*;
import com.placement.util.*;
import java.util.*;


public class MainApp {

	public static void main(String[] args) {
FileHandler fileHandler = new FileHandler();

StudentService studentSvc = new StudentService(fileHandler);
CompanyService companySvc = new CompanyService(fileHandler, studentSvc);
DriveService driveSvc = new DriveService(fileHandler, companySvc);
ApplicationService appSvc = new ApplicationService(fileHandler, studentSvc, companySvc);
AdminService adminSvc = new AdminService(studentSvc, companySvc, appSvc);
ReportService reportSvc = new ReportService(studentSvc, companySvc, appSvc, fileHandler);


StudentView studentView = new StudentView();
CompanyView companyView = new CompanyView();
DriveView driveView = new DriveView();
ApplicationView appView= new ApplicationView();
AdminView adminView = new AdminView();

StudentController studentC = new StudentController(studentView, studentSvc, appSvc);
CompanyController companyC = new CompanyController(companyView, companySvc);
DriveController driveC = new DriveController(driveView, driveSvc);
ApplicationController appC = new ApplicationController(appView, appSvc);
AdminController adminC = new AdminController(adminView, adminSvc, reportSvc);


Scanner sc = new Scanner(System.in);
boolean running = true;
while(running) {
	showMainMenu();
	System.out.println("Choose: ");
	String choice = sc.nextLine().trim();
	
	switch (choice) {
	case "1" -> studentC.run();
	case "2" -> companyC.run();
	case "3" -> driveC.run();
	case "4" -> appC.run();
	case "5" -> adminC.run();
	case "0" -> {
		System.out.println("Good bye! All Data Saved.");
		running = false;
	}
	default -> System.out.println("Invalid Choice. Try Again.");
	}
}
sc.close();

}
	private static void showMainMenu() {
		System.out.println("\n------------------------------");
		System.out.println(" \\ PLACEMENT MANAGEMENT SYSTEM \\");
		System.out.println("------------------------------");
		System.out.println("1. Student Portal");
		System.out.println("2. Company Management");
		System.out.println("3. Placement Drives");
		System.out.println("4. Job Applications");
		System.out.println("5. Admin Dashboard");
		System.out.println("0. Exit");

	}
	

}
