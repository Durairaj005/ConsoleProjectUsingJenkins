package com.example;

import java.util.LinkedHashMap;
import java.util.Map;

public class Student {

    private String name;
    private Map<String, Integer> subjectMarks;

    public Student(String name) {
        this.name = name;
        this.subjectMarks = new LinkedHashMap<>();
    }

    public void addSubject(String subject, int marks) {
        subjectMarks.put(subject, marks);
    }

    public String getName() {
        return name;
    }

    public Map<String, Integer> getSubjectMarks() {
        return subjectMarks;
    }
}
