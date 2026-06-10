package com.placement.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.placement.enums.ApplicationStatus;
import com.placement.enums.DriveStatus;
import com.placement.enums.PlacementStstus;
import com.placement.model.Company;
import com.placement.model.JobApplication;
import com.placement.model.PlacementDrive;
import com.placement.model.Student;

public class FileHandler {

    // ── File path constants ───────────────────────────────────
    private static final String STUDENTS_FILE     = "data/students.txt";
    private static final String COMPANIES_FILE    = "data/companies.txt";
    private static final String DRIVES_FILE       = "data/drives.txt";
    private static final String APPLICATIONS_FILE = "data/applications.txt";
    private static final String SEP = "|";   // field separator
    private static final String ISEP = ",";  // inner separator (skills, companyIds)

    // ════════════════════════════════════════════════════════
    // STUDENT — load / save / serialize / deserialize
    // Format: id|name|dept|cgpa|skills|email|phone|pwdHash|status
    // ════════════════════════════════════════════════════════

    public Map<String, Student> loadStudents() {
        Map<String, Student> map = new HashMap<>();
        File file = new File(STUDENTS_FILE);
        if (!file.exists()) return map; // first run — empty map

        try (BufferedReader br = new BufferedReader(
                                    new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    Student s = deserializeStudent(line);
                    map.put(s.getStudentId(), s);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }
        return map;
    }

    public void saveStudents(Map<String, Student> map) {
        try (BufferedWriter bw = new BufferedWriter(
                                    new FileWriter(STUDENTS_FILE))) {
            for (Student s : map.values()) {
                bw.write(serializeStudent(s));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    private String serializeStudent(Student s) {
        // Guard: if skills null → empty string
        String skillsStr = (s.getSkills() == null || s.getSkills().isEmpty())
                           ? ""
                           : String.join(ISEP, s.getSkills());

        return s.getStudentId()                + SEP +
               s.getName()                     + SEP +
               s.getDepartment()               + SEP +
               s.getCgpa()                     + SEP +
               skillsStr                       + SEP +
               s.getEmail()                    + SEP +
               s.getPhnNumber()              + SEP +
               s.getPassword()             + SEP +
               s.getPlacementStstus().name();
    }

    private Student deserializeStudent(String line) {
        String[] p = line.split("\\|", -1); // -1 keeps empty trailing fields

        String       id      = p[0];
        String       name    = p[1];
        String       dept    = p[2];
        double       cgpa    = Double.parseDouble(p[3]);
        List<String> skills  = p[4].isEmpty()
                               ? new ArrayList<>()
                               : new ArrayList<>(Arrays.asList(p[4].split(ISEP)));
        String       email   = p[5];
        String       phone   = p[6];
        String       pwd     = p[7];
        PlacementStstus status = PlacementStstus.valueOf(p[8]);

        Student s = new Student(id, name, dept, cgpa, skills, email, phone, pwd);
        s.setPlacementStstus(status);
        return s;
    }

    // ════════════════════════════════════════════════════════
    // COMPANY — load / save / serialize / deserialize
    // Format: id|name|role|packageLPA|reqCGPA|reqSkills|driveDate
    // ════════════════════════════════════════════════════════

    public Map<String, Company> loadCompanies() {
        Map<String, Company> map = new HashMap<>();
        File file = new File(COMPANIES_FILE);
        if (!file.exists()) return map;

        try (BufferedReader br = new BufferedReader(
                                    new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    Company c = deserializeCompany(line);
                    map.put(c.getCompanyId(), c);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading companies: " + e.getMessage());
        }
        return map;
    }

    public void saveCompanies(Map<String, Company> map) {
        try (BufferedWriter bw = new BufferedWriter(
                                    new FileWriter(COMPANIES_FILE))) {
            for (Company c : map.values()) {
                bw.write(serializeCompany(c));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving companies: " + e.getMessage());
        }
    }

    private String serializeCompany(Company c) {
        String skillsStr = (c.getRequiredSkills() == null || c.getRequiredSkills().isEmpty())
                           ? ""
                           : String.join(ISEP, c.getRequiredSkills());

        return c.getCompanyId()       + SEP +
               c.getCompanyName()     + SEP +
               c.getRole()            + SEP +
               c.getSalaryPackage()      + SEP +
               c.getRequiredCgpa()    + SEP +
               skillsStr              + SEP +
               c.getDriveDate();      // LocalDate.toString() = "2026-08-15"
    }

    private Company deserializeCompany(String line) {
        String[] p = line.split("\\|", -1);

        String       id       = p[0];
        String       name     = p[1];
        String       role     = p[2];
        double       pkg      = Double.parseDouble(p[3]);
        double       reqCgpa  = Double.parseDouble(p[4]);
        List<String> skills   = p[5].isEmpty()
                               ? new ArrayList<>()
                               : new ArrayList<>(Arrays.asList(p[5].split(ISEP)));
        LocalDate    date     = LocalDate.parse(p[6]); // parses "2026-08-15"

        return new Company(id, name, role, pkg, reqCgpa, skills, date);
    }

    // ════════════════════════════════════════════════════════
    // PLACEMENT DRIVE — load / save / serialize / deserialize
    // Format: id|name|companyIds|interviewDate|location|status
    // ════════════════════════════════════════════════════════

    public Map<String, PlacementDrive> loadDrives() {
        Map<String, PlacementDrive> map = new HashMap<>();
        File file = new File(DRIVES_FILE);
        if (!file.exists()) return map;

        try (BufferedReader br = new BufferedReader(
                                    new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    PlacementDrive d = deserializeDrive(line);
                    map.put(d.getDriveId(), d);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading drives: " + e.getMessage());
        }
        return map;
    }

    public void saveDrives(Map<String, PlacementDrive> map) {
        try (BufferedWriter bw = new BufferedWriter(
                                    new FileWriter(DRIVES_FILE))) {
            for (PlacementDrive d : map.values()) {
                bw.write(serializeDrive(d));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving drives: " + e.getMessage());
        }
    }

    private String serializeDrive(PlacementDrive d) {
        // companyIds list → "COM-A,COM-B,COM-C"
        String cIds = (d.getCompanyIds() == null || d.getCompanyIds().isEmpty())
                      ? ""
                      : String.join(ISEP, d.getCompanyIds());

        return d.getDriveId()              + SEP +
               d.getDriveName()            + SEP +
               cIds                        + SEP +
               d.getInterviewDate()        + SEP +  // LocalDate → "2026-09-01"
               d.getLocation()             + SEP +
               d.getStatus().name();               // enum → "OPEN"
    }

    private PlacementDrive deserializeDrive(String line) {
        String[] p = line.split("\\|", -1);

        String        id       = p[0];
        String        name     = p[1];
        List<String>  cIds     = p[2].isEmpty()
                                ? new ArrayList<>()
                                : new ArrayList<>(Arrays.asList(p[2].split(ISEP)));
        LocalDate     date     = LocalDate.parse(p[3]);
        String        location = p[4];
        DriveStatus   status   = DriveStatus.valueOf(p[5]);

        PlacementDrive d = new PlacementDrive(id, name, date, location);
        d.setCompanyIds(cIds);
        d.setStatus(status);
        return d;
    }

    // ════════════════════════════════════════════════════════
    // JOB APPLICATION — load / save / serialize / deserialize
    // Format: id|studentId|companyId|appliedDate|status
    // Note: InterviewRounds NOT saved to file (in-memory only for now)
    // ════════════════════════════════════════════════════════

    public Map<String, JobApplication> loadApplications() {
        Map<String, JobApplication> map = new HashMap<>();
        File file = new File(APPLICATIONS_FILE);
        if (!file.exists()) return map;

        try (BufferedReader br = new BufferedReader(
                                    new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    JobApplication a = deserializeApplication(line);
                    map.put(a.getApplicationId(), a);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading applications: " + e.getMessage());
        }
        return map;
    }

    public void saveApplications(Map<String, JobApplication> map) {
        try (BufferedWriter bw = new BufferedWriter(
                                    new FileWriter(APPLICATIONS_FILE))) {
            for (JobApplication a : map.values()) {
                bw.write(serializeApplication(a));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving applications: " + e.getMessage());
        }
    }

    private String serializeApplication(JobApplication a) {
        return a.getApplicationId()    + SEP +
               a.getStudentId()         + SEP +
               a.getCompanyId()         + SEP +
               
               a.getStatus().name();             // enum → "APPLIED"
    }

    private JobApplication deserializeApplication(String line) {
        String[] p = line.split("\\|", -1);

        String            appId     = p[0];
        String            studentId = p[1];
        String            companyId = p[2];
        
        ApplicationStatus status    = ApplicationStatus.valueOf(p[3]);

        return new JobApplication(appId, studentId, companyId, status);
    }

    // ════════════════════════════════════════════════════════
    // EXPORT — write a report String to any file path
    // ════════════════════════════════════════════════════════

    public void exportCSV(String content, String filePath) {
        try (BufferedWriter bw = new BufferedWriter(
                                    new FileWriter(filePath))) {
            bw.write(content);
        } catch (IOException e) {
            System.out.println("Export failed: " + e.getMessage());
        }
    }
}