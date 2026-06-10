package com.placement.view;
import java.util.List;
import java.util.Scanner;

import com.placement.model.PlacementDrive;
public class DriveView {
private final Scanner sc = new Scanner(System.in);

public void showMenu() {
	System.out.println("\n --------------------------------");
	System.out.println("   PLACEMENT DRIVES   ");
	System.out.println("\n --------------------------------");
	System.out.println("1. Create New Drive ");
	System.out.println("2. View All Drives ");
	System.out.println("3. Assign Company to Drive ");
	System.out.println("4. Schedule Interview Date ");
	System.out.println("5. Update Drive Status ");
	System.out.println("0. Back");
}

public void showDriveList(List<PlacementDrive> drives) {
	if(drives.isEmpty()) {
		System.out.println("No Drives Created Yet.");
		return;
	}
	
	System.out.println(" --- All Placement Drives ---");
	for(PlacementDrive d: drives) {
		System.out.println("Id  : "+d.getDriveId());
		System.out.println("Name  : "+d.getDriveName());
		System.out.println("Date  : "+d.getInterviewDate());
		System.out.println("Location  : "+d.getLocation());
		System.out.println("Status  : "+d.getStatus());
		System.out.println("Companies  : "+d.getCompanyIds());
		System.out.println("----------------------------------------");
	}
}

public void showMessage(String message) {
	System.out.println("[INFO] "+message);
}

public String getInput(String prompt) {
	System.out.println(prompt+ ": ");
	return sc.nextLine().trim();
}
}
