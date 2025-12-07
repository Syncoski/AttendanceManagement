package com.mycompany.test;

import java.time.LocalDate;
import java.time.LocalTime;

public class AttendanceRecord {
    private String studentId;
    private String studentName;
    private String attendanceStatus;
    private LocalDate date;
    private LocalTime timeIn;
    private String remarks;

    public AttendanceRecord(String studentId, String studentName, LocalDate date) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.date = date;
        this.attendanceStatus = "Absent";
        this.timeIn = null;
        this.remarks = "";
    }

    public void markPresent(LocalTime timeIn) {
        this.attendanceStatus = "Present";
        this.timeIn = timeIn;
        this.remarks = "";
    }

    public void markLate(LocalTime timeIn) {
        this.attendanceStatus = "Late";
        this.timeIn = timeIn;
        this.remarks = "Arrived late";
    }

    public void markAbsent() {
        this.attendanceStatus = "Absent";
        this.timeIn = null;
        this.remarks = "";
    }

    public void markExcused(String reason) {
        this.attendanceStatus = "Excused";
        this.timeIn = null;
        this.remarks = reason;
    }

    public String getAttendanceDetails() {
        String timeInfo = (timeIn != null) ? " at " + timeIn : "";
        return String.format("%s (%s): %s%s - %s", 
            studentName, studentId, attendanceStatus, timeInfo, remarks);
    }

    public String getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getAttendanceStatus() { return attendanceStatus; }
    public LocalTime getTimeIn() { return timeIn; }
    public LocalDate getDate() { return date; }
    public String getRemarks() { return remarks; }
}