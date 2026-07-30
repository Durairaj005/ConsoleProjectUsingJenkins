package com.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ResultService resultService = new ResultService();

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   STUDENT RESULT MANAGEMENT SYSTEM       ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        while (true) {

            // ── Student Name ─────────────────────────────────────────
            System.out.print("Enter Student Name (or 'exit' to quit): ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("exit")) {
                System.out.println();
                System.out.println("Thank you for using Student Result System. Goodbye!");
                break;
            }

            if (name.isEmpty()) {
                System.out.println("  ⚠  Name cannot be empty. Please try again.");
                System.out.println();
                continue;
            }

            Student student = new Student(name);

            // ── Number of Subjects ───────────────────────────────────
            int numSubjects = 0;
            while (true) {
                System.out.print("How many subjects? (1-10): ");
                String input = scanner.nextLine().trim();
                try {
                    numSubjects = Integer.parseInt(input);
                    if (numSubjects < 1 || numSubjects > 10) {
                        System.out.println("  ⚠  Please enter a number between 1 and 10.");
                    } else {
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("  ⚠  Invalid number. Please enter digits only.");
                }
            }

            System.out.println();

            // ── Subject Names and Marks ──────────────────────────────
            for (int i = 1; i <= numSubjects; i++) {

                System.out.print("  Subject " + i + " Name  : ");
                String subject = scanner.nextLine().trim();
                if (subject.isEmpty()) subject = "Subject " + i;

                int marks = 0;
                while (true) {
                    System.out.print("  Subject " + i + " Marks : ");
                    String marksInput = scanner.nextLine().trim();
                    try {
                        marks = Integer.parseInt(marksInput);
                        if (marks < 0 || marks > 100) {
                            System.out.println("  ⚠  Marks must be between 0 and 100.");
                        } else {
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("  ⚠  Invalid marks. Please enter digits only.");
                    }
                }

                student.addSubject(subject, marks);
                System.out.println();
            }

            // ── Print Result ─────────────────────────────────────────
            System.out.println();
            resultService.printResult(student);
            System.out.println();

            // ── Another Student? ─────────────────────────────────────
            System.out.print("Add another student? (yes/no): ");
            String again = scanner.nextLine().trim();
            System.out.println();
            if (!again.equalsIgnoreCase("yes") && !again.equalsIgnoreCase("y")) {
                System.out.println("Thank you for using Student Result System. Goodbye!");
                break;
            }
        }

        scanner.close();
    }
}
