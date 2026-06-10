package com.placement.controller;

import java.time.LocalDate;

import com.placement.enums.DriveStatus;
import com.placement.exception.PlacementException;
import com.placement.model.PlacementDrive;
import com.placement.service.DriveService;
import com.placement.view.DriveView;

public class DriveController {
private final DriveView view;
private final DriveService service;

public DriveController(DriveView view, DriveService service) {
	this.view=view;
	this.service= service;
}

public void run() {
	boolean back = false;
	while(!back) {
		view.showMenu();
		String choice = view.getInput("Choice");
		switch(choice) {
		case "1" -> handleCreate();
		case "2" -> view.showDriveList(service.getAllDrives());
		case "3" -> handleAssignCompany();
		case "4" -> handleSchedule();
		case "5" -> handleUpdateStatus();
		case "0" -> back = true;
		default -> view.showMessage("Invalid Choice");
		
		}
	}
}



private void handleCreate() {
	try {
		String name = view.getInput("Drive Name");
		String location=view.getInput("Location");
		String dateStr = view.getInput("Interview Date (YYYY-MM-DD)");
		PlacementDrive drive = new PlacementDrive(null, name, LocalDate.parse(dateStr), location);
            service.createDrive(drive);
            view.showMessage("Drive created! ID: " + drive.getDriveId());
	}
	catch(Exception e) {
		view.showMessage("Drive Created! ID: " +e.getMessage());
	}
}

private void handleAssignCompany() {
    try {
        String driveId   = view.getInput("Drive ID");
        String companyId = view.getInput("Company ID");
        service.assignCompany(driveId, companyId);
        view.showMessage("Company assigned to drive!");
    } catch (PlacementException e) {
        view.showMessage("Error: " + e.getMessage());
    }
}


private void handleSchedule() {
    try {
        String driveId = view.getInput("Drive ID");
        String dateStr = view.getInput("New Interview Date (YYYY-MM-DD)");
        service.scheduleInterview(driveId, LocalDate.parse(dateStr));
        view.showMessage("Interview date updated!");
    } catch (Exception e) {
        view.showMessage("Error: " + e.getMessage());
    }
}

private void handleUpdateStatus() {
    try {
        String driveId = view.getInput("Drive ID");
        view.showMessage("Status options: OPEN / ONGOING / CLOSED");
        String statusStr = view.getInput("New Status");
        DriveStatus status = DriveStatus.valueOf(statusStr.toUpperCase());
        service.updateStatus(driveId, status);
        view.showMessage("Drive status updated to " + status);
    } catch (IllegalArgumentException e) {
        view.showMessage("Error: Invalid status. Use OPEN, ONGOING or CLOSED.");
    } catch (PlacementException e) {
        view.showMessage("Error: " + e.getMessage());
    }
}

}
