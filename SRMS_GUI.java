package srms.main;

import srms.model.Student;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SRMS_GUI {

    private ArrayList<Student> students = new ArrayList<>();
    private JFrame frame;
    private JTextArea displayArea;

    public SRMS_GUI() {
        // Create main frame
        frame = new JFrame("Student Result Management System");
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Display area
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Buttons panel
        JPanel panel = new JPanel();
        JButton addButton = new JButton("Add Student");
        JButton searchButton = new JButton("Search by LC");
        JButton displayButton = new JButton("Display All");
        JButton exitButton = new JButton("Exit");

        panel.add(addButton);
        panel.add(searchButton);
        panel.add(displayButton);
        panel.add(exitButton);

        frame.add(panel, BorderLayout.SOUTH);

        // Button actions
        addButton.addActionListener(e -> addStudent());
        searchButton.addActionListener(e -> searchStudent());
        displayButton.addActionListener(e -> displayAll());
        exitButton.addActionListener(e -> frame.dispose());

        frame.setVisible(true);
    }

    // Method to add a student
    private void addStudent() {
        try {
            String name = JOptionPane.showInputDialog(frame, "Enter student name:");
            String dob = JOptionPane.showInputDialog(frame, "Enter DOB (dd/mm/yyyy):");

            int semester = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter semester:"));
            String lcNumber = JOptionPane.showInputDialog(frame, "Enter LC Number:");

            int cn = getValidMark("Computer Network");
            int os = getValidMark("Operating System");
            int ce = getValidMark("Computer Ethics");
            int co = getValidMark("Computer Organization");
            int oop = getValidMark("OOP");

            Student s = new Student(name, dob, semester, lcNumber, cn, os, ce, co, oop);
            students.add(s);

            JOptionPane.showMessageDialog(frame, "Student added successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error! Please enter valid inputs.");
        }
    }

    // Method to validate marks input
    private int getValidMark(String subject) {
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(frame, "Enter marks for " + subject + " (0-100):");
                int mark = Integer.parseInt(input);
                if (mark < 0 || mark > 100) throw new Exception();
                return mark;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Invalid input! Marks must be 0-100.");
            }
        }
    }

    // Search student by LC Number
    private void searchStudent() {
        String lc = JOptionPane.showInputDialog(frame, "Enter LC Number to search:");
        for (Student s : students) {
            if (s.getLcNumber().equalsIgnoreCase(lc)) {
                displayArea.setText("===== Student Report =====\n");
                displayArea.append(formatStudentReport(s));
                return;
            }
        }
        JOptionPane.showMessageDialog(frame, "Student not found!");
    }

    // Display all students
    private void displayAll() {
        if (students.isEmpty()) {
            displayArea.setText("No students added yet.");
            return;
        }
        displayArea.setText("===== All Students Reports =====\n\n");
        for (Student s : students) {
            displayArea.append(formatStudentReport(s) + "\n");
        }
    }

    // Format student report as string
    private String formatStudentReport(Student s) {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(s.getName()).append("\n");
        sb.append("DOB: ").append(s.getDob()).append("\n");
        sb.append("Semester: ").append(s.getSemester()).append("\n");
        sb.append("LC Number: ").append(s.getLcNumber()).append("\n");
        sb.append("Marks:\n");
        sb.append("  Computer Network: ").append(s.getComputerNetwork()).append("\n");
        sb.append("  Operating System: ").append(s.getOperatingSystem()).append("\n");
        sb.append("  Computer Ethics: ").append(s.getComputerEthics()).append("\n");
        sb.append("  Computer Organization: ").append(s.getComputerOrganization()).append("\n");
        sb.append("  OOP: ").append(s.getOop()).append("\n");
        sb.append("Total Marks: ").append(s.getTotalMarks()).append("\n");
        sb.append("Percentage: ").append(String.format("%.2f", s.getPercentage())).append("%\n");
        sb.append("Result: ").append(s.getResult()).append("\n");
        sb.append("Review: ").append(s.getReview()).append("\n");
        sb.append("==============================\n");
        return sb.toString();
    }

    public static void main(String[] args) {
        new SRMS_GUI();
    }
}