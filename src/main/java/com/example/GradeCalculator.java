package com.example;

public class GradeCalculator {

    public int calculateTotal(java.util.Map<String, Integer> subjectMarks) {
        int total = 0;
        for (int marks : subjectMarks.values()) {
            total += marks;
        }
        return total;
    }

    public double calculateAverage(java.util.Map<String, Integer> subjectMarks) {
        if (subjectMarks.isEmpty()) return 0.0;
        int total = calculateTotal(subjectMarks);
        return (double) total / subjectMarks.size();
    }

    public String calculateGrade(double average) {
        if (average >= 90) return "A+";
        else if (average >= 80) return "A";
        else if (average >= 70) return "B";
        else if (average >= 60) return "C";
        else if (average >= 50) return "D";
        else return "F";
    }

    public String determineStatus(double average) {
        return average >= 50 ? "PASS" : "FAIL";
    }
}
