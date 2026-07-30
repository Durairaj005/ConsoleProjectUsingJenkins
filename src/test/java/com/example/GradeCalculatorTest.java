package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class GradeCalculatorTest {

    private GradeCalculator calculator;
    private Map<String, Integer> sampleMarks;

    @BeforeEach
    void setUp() {
        calculator  = new GradeCalculator();
        sampleMarks = new LinkedHashMap<>();
        sampleMarks.put("Math",    95);
        sampleMarks.put("Science", 90);
        sampleMarks.put("English", 88);
    }

    // ─── Total Marks Tests ───────────────────────────────────────────────────

    @Test
    void testCalculateTotal_correctSum() {
        int total = calculator.calculateTotal(sampleMarks);
        assertEquals(273, total, "Total should be 273");
    }

    @Test
    void testCalculateTotal_emptyMap_returnsZero() {
        int total = calculator.calculateTotal(new LinkedHashMap<>());
        assertEquals(0, total, "Total of empty map should be 0");
    }

    @Test
    void testCalculateTotal_singleSubject() {
        Map<String, Integer> single = new LinkedHashMap<>();
        single.put("Math", 80);
        assertEquals(80, calculator.calculateTotal(single));
    }

    // ─── Average Tests ───────────────────────────────────────────────────────

    @Test
    void testCalculateAverage_correctAverage() {
        double average = calculator.calculateAverage(sampleMarks);
        assertEquals(91.0, average, 0.01, "Average should be 91.0");
    }

    @Test
    void testCalculateAverage_emptyMap_returnsZero() {
        double average = calculator.calculateAverage(new LinkedHashMap<>());
        assertEquals(0.0, average, "Average of empty map should be 0.0");
    }

    // ─── Grade Tests ─────────────────────────────────────────────────────────

    @ParameterizedTest
    @CsvSource({
        "95.0, A+",
        "90.0, A+",
        "85.0, A",
        "80.0, A",
        "75.0, B",
        "70.0, B",
        "65.0, C",
        "60.0, C",
        "55.0, D",
        "50.0, D",
        "45.0, F",
        "0.0,  F"
    })
    void testCalculateGrade(double average, String expectedGrade) {
        String grade = calculator.calculateGrade(average);
        assertEquals(expectedGrade.trim(), grade,
            "Grade for average " + average + " should be " + expectedGrade.trim());
    }

    // ─── Status Tests ─────────────────────────────────────────────────────────

    @Test
    void testDetermineStatus_pass() {
        assertEquals("PASS", calculator.determineStatus(91.0));
    }

    @Test
    void testDetermineStatus_fail() {
        assertEquals("FAIL", calculator.determineStatus(40.0));
    }

    @Test
    void testDetermineStatus_borderline_exactlyFifty_isPass() {
        assertEquals("PASS", calculator.determineStatus(50.0));
    }

    @Test
    void testDetermineStatus_justBelowFifty_isFail() {
        assertEquals("FAIL", calculator.determineStatus(49.9));
    }
}
