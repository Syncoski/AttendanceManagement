package com.mycompany.test;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Test {
    private static Scanner scanner = new Scanner(System.in);
    private static AttendanceManager manager = new AttendanceManager();
    private static ClassAttendanceSheet currentSheet = null;

    public static void main(String[] args) {
        System.out.println("Starting Attendance Management System...\n");

        boolean running = true;
        while (running) {
            displayMainMenu();
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    createSubjectFolderInteractive();
                    break;
                case "2":
                    addClassInteractive();
                    break;
                case "3":
                    markAttendanceInteractive();
                    break;
                case "4":
                    generateReport();
                    break;
                case "5":
                    manager.displaySystemOverview();
                    break;
                case "6":
                    saveData();
                    break;
                case "7":
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n=== ATTENDANCE MANAGEMENT SYSTEM ===");
        System.out.println("1. Create Subject Folder");
        System.out.println("2. Add Class to Subject");
        System.out.println("3. Mark Attendance");
        System.out.println("4. Generate Report");
        System.out.println("5. View System Overview");
        System.out.println("6. Save Data");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void createSubjectFolderInteractive() {
        System.out.print("\nEnter subject name: ");
        String subject = scanner.nextLine().trim();
        System.out.print("Enter folder name: ");
        String folderName = scanner.nextLine().trim();
        
        if (manager.createSubjectFolder(subject, folderName)) {
            System.out.println("Subject folder created successfully!");
        } else {
            System.out.println("Failed to create subject folder (may already exist).");
        }
    }

    private static void addClassInteractive() {
        System.out.print("\nEnter subject name: ");
        String subject = scanner.nextLine().trim();
        SubjectFolder folder = manager.getSubjectFolder(subject);
        
        if (folder == null) {
            System.out.println("Subject folder not found.");
            return;
        }
        
        System.out.print("Enter class name: ");
        String className = scanner.nextLine().trim();
        
        System.out.print("Enter number of students: ");
        int numStudents;
        try {
            numStudents = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
            return;
        }
        
        List<String> students = new ArrayList<>();
        for (int i = 0; i < numStudents; i++) {
            System.out.print("Enter student " + (i + 1) + " name: ");
            students.add(scanner.nextLine().trim());
        }
        
        currentSheet = folder.addClass(className, students);
        if (currentSheet != null) {
            System.out.println("Class added successfully!");
        } else {
            System.out.println("Failed to add class.");
        }
    }

    private static void markAttendanceInteractive() {
        if (currentSheet == null) {
            System.out.println("No class selected. Please add a class first.");
            return;
        }
        
        System.out.println("\nMark Attendance Options:");
        System.out.println("1. Mark Present");
        System.out.println("2. Mark Late");
        System.out.println("3. Mark Absent");
        System.out.println("4. Mark Excused");
        System.out.print("Enter option: ");
        String option = scanner.nextLine().trim();
        
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine().trim();
        
        switch (option) {
            case "1":
                System.out.print("Enter time (HH:MM format): ");
                String timeStr = scanner.nextLine().trim();
                try {
                    String[] parts = timeStr.split(":");
                    int hour = Integer.parseInt(parts[0]);
                    int minute = Integer.parseInt(parts[1]);
                    if (currentSheet.markPresent(studentId, LocalTime.of(hour, minute))) {
                        System.out.println("Marked as Present!");
                    }
                } catch (Exception e) {
                    System.out.println("Invalid time format.");
                }
                break;
            case "2":
                System.out.print("Enter time (HH:MM format): ");
                timeStr = scanner.nextLine().trim();
                try {
                    String[] parts = timeStr.split(":");
                    int hour = Integer.parseInt(parts[0]);
                    int minute = Integer.parseInt(parts[1]);
                    if (currentSheet.markLate(studentId, LocalTime.of(hour, minute))) {
                        System.out.println("Marked as Late!");
                    }
                } catch (Exception e) {
                    System.out.println("Invalid time format.");
                }
                break;
            case "3":
                if (currentSheet.markAbsent(studentId)) {
                    System.out.println("Marked as Absent!");
                }
                break;
            case "4":
                System.out.print("Enter reason for excuse: ");
                String reason = scanner.nextLine().trim();
                if (currentSheet.markExcused(studentId, reason)) {
                    System.out.println("Marked as Excused!");
                }
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private static void generateReport() {
        if (currentSheet == null) {
            System.out.println("No class selected. Please add a class first.");
            return;
        }
        
        System.out.println("\nATTENDANCE REPORT:");
        System.out.println(currentSheet.generateReport());
    }

    private static void saveData() {
        System.out.println("\nSaving data...");
        if (manager.saveAllData()) {
            System.out.println("All attendance data saved successfully!");
        } else {
            System.out.println("Error saving some attendance data!");
        }
    }

    private static void demonstratePolymorphism(IAttendanceSheet sheet) {
        System.out.println("Using interface type IAttendanceSheet:");
        System.out.println("Class type: " + sheet.getClass().getSimpleName());
        System.out.println("Report generated via interface:");
        System.out.println(sheet.generateReport());
    }
}