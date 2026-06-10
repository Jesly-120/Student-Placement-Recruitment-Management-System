package com.placement.model;
import com.placement.enums.DriveStatus;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
public class PlacementDrive {
	private String driveId;
	private String driveName;
	private List<String> companyIds;
	private LocalDate interviewDate;
	private String location;
	private DriveStatus status;
	
	public PlacementDrive() {
		this.companyIds = new ArrayList<>(); 
	}
	
	public PlacementDrive(String driveId, String driveName, LocalDate interviewDate, String location) {
		
		this.driveId= driveId;
		this.driveName= driveName;
		this.interviewDate=interviewDate;
		this.location=location;
		this.status=DriveStatus.OPEN;
		this.companyIds=new ArrayList<>();
	}
	
	public boolean isActive() {
		return status == DriveStatus.OPEN || status == DriveStatus.ONGOING;
	}
	
	
	public String getDriveId() {
		return driveId;
	}
	public String getDriveName() {
		return driveName;
	}
	public List<String> getCompanyIds() {
		return companyIds;
	}
	public LocalDate getInterviewDate() {
		return interviewDate;
	}
	public String getLocation() {
		return location;
	}
	public DriveStatus getStatus() {
		return status;
	}
	
	
	public void setDriveId(String v) {
		driveId=v;
	}
	public void setDriveName(String v) {
		driveName=v;
	}
	public void setCompanyIds(List<String> v) {
		companyIds=v;
	}
	public void setInterviewDate(LocalDate v) {
		interviewDate=v;
	}
	public void setLocation(String v) {
		location=v;
	}
	public void setStatus(DriveStatus v) {
		status=v;
	}

}
