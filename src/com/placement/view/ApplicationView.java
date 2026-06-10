package com.placement.view;

import java.util.Collection;
import java.util.List;
import java.util.Scanner;

import com.placement.model.InterviewRound;
import com.placement.model.JobApplication;
public class ApplicationView {
private final Scanner sc = new Scanner(System.in);

public void showMenu() {
	System.out.println("\n ----------------------");
	System.out.println("   JOB APPLICATIONS   ");
	System.out.println("\n ----------------------");
	System.out.println("1. Apply for Company ");
	System.out.println("2. View All Applications ");
	System.out.println("3. Update Application Status ");
	System.out.println("4. Withdraw Applications ");
	System.out.println("5. Add InterviewRound ");
	System.out.println("0. Back");
}

	public void showApplicationList(Collection<JobApplication> apps) {
		if(apps.isEmpty()) {
			System.out.println("No Applications Found");
			return;
		}
		
		System.out.println("\n --- All Applications ---");
		for(JobApplication a: apps) {
			System.out.println("ApplicationId : " +a.getApplicationId());
			System.out.println("Student       : " +a.getStudentId());
			System.out.println("Company       : " +a.getCompanyId());
			System.out.println("Status        : " +a.getStatus());
			 System.out.println("------------------------");

	}
}
	
	public void showApplicationStatus(JobApplication app) {
		System.out.println("\n--- Application Status ---");
		System.out.println("ApplicationId    : " +app.getApplicationId());
		System.out.println("Company          : " +app.getCompanyId());
		System.out.println("Status           : " +app.getStatus());
	}
	
	public void showRounds(List<InterviewRound> rounds) {
		if(rounds.isEmpty()) {
			System.out.println("No Interview Rounds Recorded.");
			return;
		}
		System.out.println("\n--- Interview rounds ---");
		for(InterviewRound r: rounds) {
			System.out.println("Round " +r.getRoundNumber()+ " | Type: "+r.getRoundType()+ " | "+r.getResult());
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
