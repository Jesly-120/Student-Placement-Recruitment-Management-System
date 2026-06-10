package com.placement.controller;

import com.placement.service.AdminService;
import com.placement.service.ReportService;
import com.placement.view.AdminView;

public class AdminController {

    private final AdminView     view;
    private final AdminService  adminService;
    private final ReportService reportService;

   
    private boolean isLoggedIn = false;

    public AdminController(AdminView view,
                            AdminService adminService,
                            ReportService reportService) {
        this.view          = view;
        this.adminService  = adminService;
        this.reportService = reportService;
    }

    public void run() {
        if (!handleLogin()) return; 
        boolean back = false;
        while (!back) {
            view.showMenu();
            String choice = view.getInput("Choice");
            switch (choice) {
                case "1" -> handleDashboard();
                case "2" -> handleViewAllStudents();
                case "3" -> view.showSelectedStudents(
                                adminService.getSelectedStudents());
                case "4" -> view.showReort(reportService.placementReport());
                case "5" -> handleDeptReport();
                case "6" -> handleCompanyReport();
                case "7" -> handleExport();
                case "0" -> { isLoggedIn = false; back = true; }
                default  -> view.showMessage("Invalid choice.");
            }
        }
    }

   
    private boolean handleLogin() {
        view.showLoginPrompt();
        String username = view.getInput("Username");
        String password = view.getInput("Password");

        if (adminService.authenticate(username, password)) {
            view.showMessage("Admin login successful!");
            isLoggedIn = true;
            return true;
        } else {
            view.showMessage("Wrong username or password.");
            return false;
        }
    }

    private void handleDashboard() {
        view.showDashboard(
            adminService.getTotalStudents(),
            adminService.getTotalCompanies(),
            adminService.getPlacementPercentage(),
            adminService.getHighestPackage(),
            adminService.getSelectedStudents().size()
        );
    }

    private void handleViewAllStudents() {
        reportService.deptWiseReport().forEach((dept, students) -> {
            view.showMessage("Department: " + dept +
                             " (" + students.size() + " students)");
            students.forEach(s -> view.showMessage(
                "  → " + s.getName() + " | CGPA: " + s.getCgpa()));
        });
    }

    private void handleDeptReport() {
        reportService.deptWiseReport().forEach((dept, students) ->
            view.showMessage(dept + ": " + students.size() + " students"));
    }

    private void handleCompanyReport() {
        reportService.companyHiringReport().forEach((cId, count) ->
            view.showMessage("Company " + cId +
                             ": " + count + " applications"));
    }

    private void handleExport() {
        String report = reportService.placementReport();
        String path   = view.getInput("Export file path (e.g. data/report.txt)");
        reportService.exportToFile(report, path);
        view.showMessage("Report exported to " + path);
    }
}