package com.placement.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.placement.enums.DriveStatus;
import com.placement.exception.PlacementException;
import com.placement.model.PlacementDrive;
import com.placement.util.FileHandler;
import com.placement.util.IdGenerator;

public class DriveService {

    private Map<String, PlacementDrive> store;
    private final FileHandler fileHandler;
    private final CompanyService companyService;

    public DriveService(FileHandler fh, CompanyService cs) {
        this.fileHandler    = fh;
        this.companyService = cs;
        this.store = fh.loadDrives();
    }

    // ── CREATE a new drive ───────────────────────────────────
    public void createDrive(PlacementDrive drive) {
        drive.setDriveId(IdGenerator.generateDriveId());
        drive.setStatus(DriveStatus.OPEN); // always starts OPEN
        store.put(drive.getDriveId(), drive);
        fileHandler.saveDrives(store);
    }

    // ── ASSIGN a company to a drive ──────────────────────────
    public void assignCompany(String driveId, String companyId) {
        PlacementDrive drive = findById(driveId);
        // Validate the company exists first
        companyService.findById(companyId);
        if (!drive.getCompanyIds().contains(companyId)) {
            drive.getCompanyIds().add(companyId);
            fileHandler.saveDrives(store);
        }
    }

    // ── SCHEDULE interview date ──────────────────────────────
    public void scheduleInterview(String driveId, LocalDate date) {
        PlacementDrive drive = findById(driveId);
        drive.setInterviewDate(date);
        fileHandler.saveDrives(store);
        
    }

    // ── UPDATE drive status ──────────────────────────────────
    public void updateStatus(String driveId, DriveStatus status) {
        PlacementDrive drive = findById(driveId);
        drive.setStatus(status);
        fileHandler.saveDrives(store);
    }

    // ── GET all drives ───────────────────────────────────────
    public List<PlacementDrive> getAllDrives() {
        return new ArrayList<>(store.values());
    }

    public PlacementDrive findById(String id) {
        PlacementDrive d = store.get(id);
        if (d == null) throw new PlacementException("Drive not found: "+id);
        return d;
    }
}