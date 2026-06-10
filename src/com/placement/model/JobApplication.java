package com.placement.model;
import com.placement.enums.ApplicationStatus;
import java.util.List;
import java.util.ArrayList;
public class JobApplication {
private String applicationId;
private String studentId;
private String companyId;
private ApplicationStatus status;
private List<InterviewRound> rounds;


public JobApplication() {
	this.rounds=new ArrayList<>();
}

 public JobApplication(String applicationId, String studentId, String companyId, ApplicationStatus status) {
	 this.applicationId=applicationId;
	 this.studentId=studentId;
	 this.companyId=companyId;
	 this.status=status;
	 this.rounds= new ArrayList<>();
 }
 
 public String getApplicationId()
{
	 return applicationId;
	 }
 public String getStudentId() {
	 return studentId;
 }
 public String getCompanyId() {
	 return companyId;
 }
 public ApplicationStatus getStatus() {
	 return status;
 }
 public List<InterviewRound> getRounds(){
	 return rounds;
 }
 
 
 public void setApplicationId(String v) {
	 applicationId=v;
 }
 public void setStudent(String v) {
	 studentId=v;
 }
 public void setCompanyId(String v) {
	 companyId=v;
 }
 public void setStatus(ApplicationStatus v) {
	 status=v;
 }
 public void setRounds(List<InterviewRound> v) {
	 rounds=v;
 }
}
