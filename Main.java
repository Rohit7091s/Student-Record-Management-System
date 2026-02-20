package srms.main;

import srms.model.Student;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array to store up to 80 students
        Student[] students = new Student[80];
        int studentCount = 0; // Track number of students added

        while (true) {
            // Show menu
            System.out.println("\n=== srms.model.Student Result Management System ===");
            System.out.println("1. Add srms.model.Student");
            System.out.println("2. Display srms.model.Student by LC Number");
            System.out.println("3. Display All Students");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid choice! Enter a number 1-4.");
                continue;
            }

            if (choice == 1) { // Add srms.model.Student
                if (studentCount >= 80) {
                    System.out.println("Class is full! Cannot add more students.");
                    continue;
                }

                System.out.println("\nEnter details for srms.model.Student #" + (studentCount + 1));

                // Name
                System.out.print("Enter student name: ");
                String name = sc.nextLine();

                // DOB
                System.out.print("Enter DOB (dd/mm/yyyy): ");
                String dob = sc.nextLine();

                // Semester with validation
                int semester = 0;
                while (true) {
                    try {
                        System.out.print("Enter semester: ");
                        semester = Integer.parseInt(sc.nextLine());
                        if (semester <= 0) throw new Exception();
                        break;
                    } catch (Exception e) {
                        System.out.println("Invalid input! Semester must be a positive number.");
                    }
                }

                // LC Number validation
                String lcNumber;
                while (true) {
                    System.out.print("Enter LC Number: ");
                    lcNumber = sc.nextLine();
                    if (!lcNumber.isEmpty()) break;
                    System.out.println("LC Number cannot be empty!");
                }

                // Marks input with validation
                int cn = getValidMark(sc, "Computer Network");
                int os = getValidMark(sc, "Operating System");
                int ce = getValidMark(sc, "Computer Ethics");
                int co = getValidMark(sc, "Computer Organization");
                int oop = getValidMark(sc, "OOP");

                // Create srms.model.Student object and add to array
                students[studentCount] = new Student(name, dob, semester, lcNumber, cn, os, ce, co, oop);
                studentCount++;

                System.out.println("srms.model.Student added successfully!\n");

            } else if (choice == 2) { // Search by LC Number
                System.out.print("Enter LC Number to search: ");
                String searchLC = sc.nextLine();
                boolean found = false;

                for (int i = 0; i < studentCount; i++) {
                    if (students[i].getLcNumber().equalsIgnoreCase(searchLC)) {
                        System.out.println("\n===== srms.model.Student Report =====");
                        students[i].displayReport();
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("srms.model.Student not found!");
                }

            } else if (choice == 3) { // Display All Students
                if (studentCount == 0) {
                    System.out.println("No students added yet.");
                } else {
                    System.out.println("\n===== All srms.model.Student Reports =====");
                    for (int i = 0; i < studentCount; i++) {
                        System.out.println("srms.model.Student #" + (i + 1) + " Report:");
                        students[i].displayReport();
                    }
                }

            } else if (choice == 4) { // Exit
                System.out.println("Exiting program. Goodbye!");
                break;

            } else {
                System.out.println("Invalid choice! Enter a number 1-4.");
            }
        }

        sc.close();
    }

    // Method to get valid marks between 0-100
    public static int getValidMark(Scanner sc, String subject) {
        int mark = -1;
        while (true) {
            try {
                System.out.print("Enter marks for " + subject + ": ");
                mark = Integer.parseInt(sc.nextLine());
                if (mark < 0 || mark > 100) throw new Exception();
                break;
            } catch (Exception e) {
                System.out.println("Invalid input! Marks must be a number between 0-100.");
            }
        }
        return mark;
    }
}