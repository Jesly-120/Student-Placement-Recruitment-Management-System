package com.placement.controller;
import java.time.LocalDate;
import java.util.Arrays;

import com.placement.exception.PlacementException;
import com.placement.model.Company;
import com.placement.service.CompanyService;
import com.placement.view.CompanyView;
public class CompanyController {
private final CompanyView view;
private final CompanyService service;

public CompanyController(CompanyView view, CompanyService service) {
	this.view = view;
	this.service=service;
}

public void run() {
	boolean back = false;
	while(!back) {
		view.showMenu();
		String choice = view.getInput("Choice");
		switch(choice) {
		case "1" -> handleAdd();
		case "2" -> view.showCompanyList(service.getAll());
		case "3" -> handleUpdate();
		case "4" -> handleDelete();
		case "5" -> handleViewEligible();
		case "6" -> view.showCompanyList(service.sortByPackage());
		
		case "0" -> back=true;
		default -> view.showMessage("Invalid choice");
		
		}
	}
}


private void handleAdd() {
	try {
		String name = view.getInput("Company Name");
		String role = view.getInput("Role");
		double pkg = Double.parseDouble(view.getInput("PackageLPA"));
		double reqCgpa  = Double.parseDouble(view.getInput("Required CGPA"));
        String skillStr = view.getInput("Required Skills (comma separated)");
        String dateStr  = view.getInput("Drive Date (YYYY-MM-DD)");
		
        Company c= new Company(null, name, role, pkg, reqCgpa, Arrays.asList(skillStr.split(",")), LocalDate.parse(dateStr));
        service.addCompany(c);
        view.showMessage("cOMPANY ADDED! iD: " +c.getCompanyId());
	}
	
	catch(NumberFormatException e) {
		view.showMessage("Error: Package and CGPA must be numbers.");
	}
	catch(Exception e) {
		view.showMessage("Error: " + e.getMessage());
	}
}


private void handleDelete() {
    try {
        String id = view.getInput("Enter Company ID to delete");
        service.delete(id);
        view.showMessage("Company deleted.");
    } catch (PlacementException e) {
        view.showMessage("Error: " + e.getMessage());
    }
}

private void handleUpdate() {
	try {
		String id = view.getInput("Enter Company ID to Update");
		Company c= service.findById(id);
		String name = view.getInput("New Name (Enter to keep )");
		String role = view.getInput("New Role (Enter to keep )");
		if(!name.isBlank()) {
			c.setCompanyName(name);
		}
		if(!role.isBlank()) {
			c.setRole(role);
		}
		service.update(c);
		view.showMessage("Company Updated!");
		
	}
	
	catch(PlacementException e) {
		view.showMessage("Error: " + e.getMessage());
	}
}


private void handleViewEligible() {
    try {
        String id = view.getInput("Enter Company ID");
        view.showEligibleStudents(service.getEligibleStudent(id));
    } catch (PlacementException e) {
        view.showMessage("Error: " + e.getMessage());
    }
}
}
