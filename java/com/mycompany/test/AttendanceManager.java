package com.mycompany.test;

import java.util.*;

public class AttendanceManager {
    private Map<String, SubjectFolder> subjectFolders;  

    public AttendanceManager() {
        this.subjectFolders = new HashMap<>();
    }

    public boolean createSubjectFolder(String subject, String folderName) {
        if (!subjectFolders.containsKey(subject)) {
            SubjectFolder folder = new SubjectFolder(folderName, subject);
            subjectFolders.put(subject, folder);
            System.out.println("Created folder: " + folderName + " for " + subject);
            return true;
        } else {
            System.out.println("Subject folder already exists: " + subject);
            return false;
        }
    }

    public SubjectFolder getSubjectFolder(String subject) {
        if (subjectFolders.containsKey(subject)) {
            return subjectFolders.get(subject);
        }
        System.out.println("Subject folder not found: " + subject);
        return null;
    }

    public List<String> listAllSubjects() {
        return new ArrayList<>(subjectFolders.keySet());
    }

    public boolean saveAllData() {
        boolean allSaved = true;
        for (SubjectFolder folder : subjectFolders.values()) {
            if (!folder.saveAllSheets()) {
                allSaved = false;
            }
        }
        return allSaved;
    }

    public void displaySystemOverview() {
        System.out.println("\n=== ATTENDANCE MANAGEMENT SYSTEM OVERVIEW ===");
        for (String subject : subjectFolders.keySet()) {
            SubjectFolder folder = subjectFolders.get(subject);
            System.out.println("\nSubject: " + subject + " (Folder: " + folder.getFolderName() + ")");
            List<String> classes = folder.listAllClasses();
            if (classes.isEmpty()) {
                System.out.println("  No classes added yet");
            } else {
                for (String className : classes) {
                    System.out.println("  - " + className);
                }
            }
        }
        System.out.println("\n" + "=".repeat(50));
    }
}