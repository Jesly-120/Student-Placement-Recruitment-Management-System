package com.placement.service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.placement.model.JobApplication;
import com.placement.model.Student;
import com.placement.util.FileHandler;
public class ReportService {
private final StudentService studentService;
private final CompanyService     companyService;
private final ApplicationService appService;
private final FileHandler        fileHandler;

public ReportService(StudentService ss, CompanyService cs, ApplicationService as, FileHandler fh) {
	 this.studentService = ss;
     this.companyService = cs;
     this.appService     = as;
     this.fileHandler    = fh;
}

public String placementReport() {
	StringBuilder sb = new StringBuilder();
	sb.append("-----PLACEMENT REPORT ----\n");
	for(Student s: studentService.getAll()) {
		sb.append(s.getName()).append(" | ").append(s.getDepartment()).append(" | CGPA: ").append(s.getCgpa()).append(" | ").append(s.getPlacementStstus()).append("\n");
	}
	return sb.toString();	
}

// ── DEPARTMENT-WISE report ───────────────────────────────
public Map<String, List<Student>> deptWiseReport() {
    Map<String, List<Student>> deptMap = new HashMap<>();
    for (Student s : studentService.getAll()) {
        String dept = s.getDepartment();
        // If dept not in map yet, create new list for it
        if (!deptMap.containsKey(dept)) {
            deptMap.put(dept, new ArrayList<>());
        }
        deptMap.get(dept).add(s); // add student to their dept list
    }
    return deptMap;
}

// ── COMPANY-WISE hiring report ───────────────────────────
public Map<String, Long> companyHiringReport() {
    Map<String, Long> hiringMap = new HashMap<>();
    for (JobApplication app : appService.getAll()) {
        String cId = app.getCompanyId();
        // count applications per company
        hiringMap.put(cId, hiringMap.getOrDefault(cId, 0L) + 1);
    }
    return hiringMap;
}

// ── EXPORT report to file ────────────────────────────────
public void exportToFile(String content, String filePath) {
    fileHandler.exportCSV(content, filePath);
}
}
