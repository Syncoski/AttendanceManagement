package com.mycompany.test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class ClassAttendanceSheet implements IAttendanceSheet {
    private String className;
    private String subject;
    private LocalDate date;
    private Map<String, AttendanceRecord> students;  
    private List<String> studentList;  

    public ClassAttendanceSheet(String className, String subject, LocalDate date, List<String> studentList) {
        this.className = className;
        this.subject = subject;
        this.date = date;
        this.studentList = new ArrayList<>(studentList);
        this.students = new HashMap<>();
        
        initializeStudents();
    }

    private void initializeStudents() {
        for (String studentName : studentList) {
            String studentId = generateStudentId(studentName);
            AttendanceRecord record = new AttendanceRecord(studentId, studentName, date);
            record.markAbsent();  
            students.put(studentId, record);
        }
    }

    private String generateStudentId(String studentName) {
        return studentName.toLowerCase().replace(" ", "_") + "_id";
    }

    @Override
    public boolean markPresent(String studentId, LocalTime timeIn) {
        if (students.containsKey(studentId)) {
            students.get(studentId).markPresent(timeIn);
            System.out.println("Marked present: " + studentId);
            return true;
        }
        System.out.println("Student not found: " + studentId);
        return false;
    }

    @Override
    public boolean markLate(String studentId, LocalTime timeIn) {
        if (students.containsKey(studentId)) {
            students.get(studentId).markLate(timeIn);
            System.out.println("Marked late: " + studentId);
            return true;
        }
        System.out.println("Student not found: " + studentId);
        return false;
    }

    @Override
    public boolean markAbsent(String studentId) {
        if (students.containsKey(studentId)) {
            students.get(studentId).markAbsent();
            System.out.println("Marked absent: " + studentId);
            return true;
        }
        System.out.println("Student not found: " + studentId);
        return false;
    }

    @Override
    public boolean markExcused(String studentId, String reason) {
        if (students.containsKey(studentId)) {
            students.get(studentId).markExcused(reason);
            System.out.println("Marked excused: " + studentId);
            return true;
        }
        System.out.println("Student not found: " + studentId);
        return false;
    }

    @Override
    public String getAttendanceStatus(String studentId) {
        if (students.containsKey(studentId)) {
            return students.get(studentId).getAttendanceStatus();
        }
        return "Not Found";
    }

    @Override
    public String generateReport() {
        StringBuilder report = new StringBuilder();
        
        report.append("Attendance Report for ").append(className)
              .append(" - ").append(subject).append(" - ").append(date).append("\n");
        report.append("=".repeat(50)).append("\n");
        
        int presentCount = 0, absentCount = 0, lateCount = 0, excusedCount = 0;
        
        for (AttendanceRecord record : students.values()) {
            String status = record.getAttendanceStatus();
            
            switch (status) {
                case "Present": presentCount++; break;
                case "Absent": absentCount++; break;
                case "Late": lateCount++; break;
                case "Excused": excusedCount++; break;
            }
            
            String timeInfo = "";
            if (status.equals("Present") || status.equals("Late")) {
                timeInfo = " at " + record.getTimeIn();
            }
            
            report.append(record.getStudentName()).append(": ")
                  .append(status).append(timeInfo);
            
            if (!record.getRemarks().isEmpty()) {
                report.append(" (").append(record.getRemarks()).append(")");
            }
            report.append("\n");
        }
        
        report.append("=".repeat(50)).append("\n");
        report.append(String.format("Summary: Present: %d, Late: %d, Absent: %d, Excused: %d, Total: %d",
            presentCount, lateCount, absentCount, excusedCount, students.size()));
        
        return report.toString();
    }

    @Override
public boolean saveToFile() {
    try {
        // Create folder for the subject
        java.io.File subjectFolder = new java.io.File(subject);
        if (!subjectFolder.exists()) subjectFolder.mkdirs();

        // File for this class
        String filename = className + "_" + date + ".txt";
        java.io.File file = new java.io.File(subjectFolder, filename);

        try (java.io.PrintWriter writer = new java.io.PrintWriter(file)) {
            writer.println("Attendance Report for " + className + " - " + subject + " - " + date);
            writer.println("==================================================");

            for (AttendanceRecord record : students.values()) {
                writer.print(record.getStudentName() + ": " + record.getAttendanceStatus());
                if (!record.getRemarks().isEmpty()) {
                    writer.print(" (" + record.getRemarks() + ")");
                }
                writer.println();
            }
        }

        System.out.println("Saved file: " + file.getAbsolutePath());
        return true;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}


    @Override
    public boolean loadFromFile() {
        try {
            String filename = subject + "_" + className + "_" + date + ".txt";
            System.out.println("Loading from file: " + filename);
            return true;
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
            return false;
        }
    }

    public void displayAllStudents() {
        System.out.println("\nStudents in " + className + ":");
        for (String studentName : studentList) {
            String studentId = generateStudentId(studentName);
            System.out.println(" - " + studentName + " (ID: " + studentId + ")");
        }
    }

    public String getClassName() { return className; }
    public String getSubject() { return subject; }
    public LocalDate getDate() { return date; }
    public Map<String, AttendanceRecord> getStudents() { return new HashMap<>(students); }
}