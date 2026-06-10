package com.placement.controller;

import java.time.LocalDate;

import com.placement.enums.ApplicationStatus;
import com.placement.exception.PlacementException;
import com.placement.model.InterviewRound;
import com.placement.model.JobApplication;
import com.placement.service.ApplicationService;
import com.placement.view.ApplicationView;

public class ApplicationController {

    private final ApplicationView    view;
    private final ApplicationService service;

    public ApplicationController(ApplicationView view,
                                   ApplicationService service) {
        this.view    = view;
        this.service = service;
    }

    public void run() {
        boolean back = false;
        while (!back) {
            view.showMenu();
            String choice = view.getInput("Choice");
            switch (choice) {
                case "1" -> handleApply();
                case "2" -> view.showApplicationList(service.getAll());
                case "3" -> handleUpdateStatus();
                case "4" -> handleWithdraw();
                case "5" -> handleAddRound();
                case "0" -> back = true;
                default  -> view.showMessage("Invalid choice.");
            }
        }
    }

    private void handleApply() {
        try {
            String sId = view.getInput("Student ID");
            String cId = view.getInput("Company ID");
            service.apply(sId, cId);
            view.showMessage("Application submitted!");
        } catch (PlacementException e) {
            view.showMessage("Error: " + e.getMessage());
        }
    }

    private void handleUpdateStatus() {
        try {
            String appId = view.getInput("Application ID");
            view.showMessage("Status options: APPLIED / SHORTLISTED / REJECTED / SELECTED");
            String statusStr = view.getInput("New Status");
            ApplicationStatus status =
                ApplicationStatus.valueOf(statusStr.toUpperCase());
            service.updateStatus(appId, status);
            view.showMessage("Status updated to " + status);
        } catch (IllegalArgumentException e) {
            view.showMessage("Error: Invalid status value.");
        } catch (PlacementException e) {
            view.showMessage("Error: " + e.getMessage());
        }
    }

    private void handleWithdraw() {
        try {
            String appId = view.getInput("Application ID to withdraw");
            service.withdraw(appId);
            view.showMessage("Application withdrawn.");
        } catch (PlacementException e) {
            view.showMessage("Error: " + e.getMessage());
        }
    }

    private void handleAddRound() {
        try {
            String appId    = view.getInput("Application ID");
            int    roundNum  = Integer.parseInt(view.getInput("Round Number"));
            String type     = view.getInput("Round Type (Aptitude/Technical/HR)");
            String result   = view.getInput("Result (PASS/FAIL)");

            InterviewRound round = new InterviewRound(roundNum, type, result, LocalDate.now());
            service.addRound(appId, round);
            view.showMessage("Interview round recorded!");
        } catch (NumberFormatException e) {
            view.showMessage("Error: Round number must be a number.");
        } catch (PlacementException e) {
            view.showMessage("Error: " + e.getMessage());
        }
    }

    
}
