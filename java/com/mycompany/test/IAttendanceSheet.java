package com.mycompany.test;

import java.time.LocalTime;

public interface IAttendanceSheet {

    boolean markPresent(String studentId, LocalTime timeIn);
    boolean markLate(String studentId, LocalTime timeIn);
    boolean markAbsent(String studentId);
    boolean markExcused(String studentId, String reason);
    
    String getAttendanceStatus(String studentId);
    String generateReport();
    boolean saveToFile();
    boolean loadFromFile();
}