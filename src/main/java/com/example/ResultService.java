package com.example;

public class ResultService {

    private GradeCalculator gradeCalculator;

    public ResultService() {
        this.gradeCalculator = new GradeCalculator();
    }

    public void printResult(Student student) {
        java.util.Map<String, Integer> marks = student.getSubjectMarks();

        int total       = gradeCalculator.calculateTotal(marks);
        double average  = gradeCalculator.calculateAverage(marks);
        String grade    = gradeCalculator.calculateGrade(average);
        String status   = gradeCalculator.determineStatus(average);

        System.out.println("========================================");
        System.out.println("   STUDENT RESULT MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Student Name : " + student.getName());
        System.out.println();
        System.out.println("Subject Marks:");
        for (java.util.Map.Entry<String, Integer> entry : marks.entrySet()) {
            System.out.printf("  %-10s : %d%n", entry.getKey(), entry.getValue());
        }
        System.out.println();
        System.out.println("Total Marks  : " + total);
        System.out.printf("Average      : %.1f%n", average);
        System.out.println("Grade        : " + grade);
        System.out.println("Status       : " + status);
        System.out.println();
        System.out.println("========================================");
    }
}
