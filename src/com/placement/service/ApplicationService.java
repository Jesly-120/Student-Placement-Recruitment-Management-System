package com.placement.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.placement.enums.ApplicationStatus;
import com.placement.enums.PlacementStstus;
import com.placement.exception.DuplicateApplicationException;
import com.placement.exception.InEligibleStudentException;
import com.placement.exception.PlacementException;
import com.placement.model.Company;
import com.placement.model.InterviewRound;
import com.placement.model.JobApplication;
import com.placement.model.Student;
import com.placement.util.FileHandler;
import com.placement.util.IdGenerator;

public class ApplicationService {

    private Map<String, JobApplication> store;
    private final FileHandler      fileHandler;
    private final StudentService  studentService;
    private final CompanyService  companyService;

    public ApplicationService(FileHandler fh,
                               StudentService ss,
                               CompanyService cs) {
        this.fileHandler    = fh;
        this.studentService = ss;
        this.companyService = cs;
        this.store = fh.loadApplications();
    }

  
    public void apply(String studentId, String companyId) {

        if (checkDuplicate(studentId, companyId)) {
            throw new DuplicateApplicationException(studentId, companyId);
        }

        Student student = studentService.findById(studentId);
        Company company = companyService.findById(companyId);
        if (company.isEligible(student)) {
            throw new InEligibleStudentException(
                "CGPA " + student.getCgpa() +
                " is below required " + company.getRequiredCgpa());
        }

        JobApplication app = new JobApplication( IdGenerator.generateApplicationId(), studentId,companyId, ApplicationStatus.APPLIED   );
        store.put(app.getApplicationId(), app);
        fileHandler.saveApplications(store);
    }

    public boolean checkDuplicate(String sId, String cId) {
        for (JobApplication a : store.values()) {
            if (a.getStudentId().equals(sId) &&
                a.getCompanyId().equals(cId)) {
                return true; // duplicate found
            }
        }
        return false;
    }

    public void updateStatus(String appId, ApplicationStatus status) {
        JobApplication app = store.get(appId);
        if (app == null)
            throw new PlacementException("Application not found: "+appId);

        app.setStatus(status);

        if (status == ApplicationStatus.SELECTED) {
            Student s = studentService.findById(app.getStudentId());
            s.setPlacementStstus(PlacementStstus.PLACED);
            studentService.update(s); // save student update too
        }
        fileHandler.saveApplications(store);
    }

    public void withdraw(String appId) {
        if (!store.containsKey(appId))
            throw new PlacementException("Application not found");
        store.remove(appId);
        fileHandler.saveApplications(store);
    }

    public void addRound(String appId, InterviewRound round) {
        JobApplication app = store.get(appId);
        if (app == null)
            throw new PlacementException("Application not found");
        app.getRounds().add(round);
        fileHandler.saveApplications(store);
    }

    public List<JobApplication> getByStudentId(String sId) {
        List<JobApplication> result = new ArrayList<>();
        for (JobApplication a : store.values()) {
            if (a.getStudentId().equals(sId)) result.add(a);
        }
        return result;
    }

    public Collection<JobApplication> getAll() { return store.values(); }
}