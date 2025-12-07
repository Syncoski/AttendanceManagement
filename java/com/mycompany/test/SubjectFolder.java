package com.mycompany.test;

import java.time.LocalDate;
import java.util.*;

public class SubjectFolder {
    private String folderName;
    private String subject;
    private Map<String, ClassAttendanceSheet> attendanceSheets; 

    public SubjectFolder(String folderName, String subject) {
        this.folderName = folderName;
        this.subject = subject;
        this.attendanceSheets = new HashMap<>();
    }

    public ClassAttendanceSheet addClass(String className, List<String> studentList) {
        ClassAttendanceSheet sheet = new ClassAttendanceSheet(className, subject, LocalDate.now(), studentList);
        attendanceSheets.put(className, sheet);
        System.out.println("Added class: " + className + " to " + folderName);
        return sheet;
    }

    public ClassAttendanceSheet getClassSheet(String className) {
        if (attendanceSheets.containsKey(className)) {
            return attendanceSheets.get(className);
        }
        System.out.println("Class not found: " + className);
        return null;
    }

    public List<String> listAllClasses() {
        return new ArrayList<>(attendanceSheets.keySet());
    }

    public boolean saveAllSheets() {
        boolean allSaved = true;
        for (ClassAttendanceSheet sheet : attendanceSheets.values()) {
            if (!sheet.saveToFile()) {
                allSaved = false;
            }
        }
        return allSaved;
    }

    public void displayFolderContents() {
        System.out.println("\n=== " + folderName + " (" + subject + ") ===");
        for (String className : attendanceSheets.keySet()) {
            System.out.println(" - " + className);
        }
    }

    public String getFolderName() { return folderName; }
    public String getSubject() { return subject; }
    public Map<String, ClassAttendanceSheet> getAttendanceSheets() { 
        return new HashMap<>(attendanceSheets); 
    }
}