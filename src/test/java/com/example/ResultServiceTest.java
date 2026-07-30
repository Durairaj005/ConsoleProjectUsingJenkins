package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class ResultServiceTest {

    private ResultService resultService;
    private Student       passingStudent;
    private Student       failingStudent;

    @BeforeEach
    void setUp() {
        resultService = new ResultService();

        passingStudent = new Student("Durai");
        passingStudent.addSubject("Math",    95);
        passingStudent.addSubject("Science", 90);
        passingStudent.addSubject("English", 88);

        failingStudent = new Student("Ram");
        failingStudent.addSubject("Math",    30);
        failingStudent.addSubject("Science", 25);
        failingStudent.addSubject("English", 20);
    }

    @Test
    void testPrintResult_containsStudentName() {
        String output = captureOutput(() -> resultService.printResult(passingStudent));
        assertTrue(output.contains("Durai"), "Output should contain student name");
    }

    @Test
    void testPrintResult_passingStudent_showsPass() {
        String output = captureOutput(() -> resultService.printResult(passingStudent));
        assertTrue(output.contains("PASS"), "Passing student should show PASS status");
    }

    @Test
    void testPrintResult_failingStudent_showsFail() {
        String output = captureOutput(() -> resultService.printResult(failingStudent));
        assertTrue(output.contains("FAIL"), "Failing student should show FAIL status");
    }

    @Test
    void testPrintResult_containsGrade() {
        String output = captureOutput(() -> resultService.printResult(passingStudent));
        assertTrue(output.contains("A+"), "Output should show grade A+");
    }

    @Test
    void testPrintResult_containsSubjectMarks() {
        String output = captureOutput(() -> resultService.printResult(passingStudent));
        assertTrue(output.contains("95"), "Output should contain Math marks 95");
        assertTrue(output.contains("90"), "Output should contain Science marks 90");
        assertTrue(output.contains("88"), "Output should contain English marks 88");
    }

    @Test
    void testPrintResult_containsTotalAndAverage() {
        String output = captureOutput(() -> resultService.printResult(passingStudent));
        assertTrue(output.contains("273"), "Output should contain total marks 273");
        assertTrue(output.contains("91.0"), "Output should contain average 91.0");
    }

    // ─── Helper ──────────────────────────────────────────────────────────────

    private String captureOutput(Runnable runnable) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream originalOut    = System.out;
        System.setOut(new PrintStream(baos));
        try {
            runnable.run();
        } finally {
            System.setOut(originalOut);
        }
        return baos.toString();
    }
}
