package srms.model;

public class Student extends Person {
    // Getter for LC Number
    public String getLcNumber() {
        return lcNumber;
    }
    // Unique LC number for student
    private String lcNumber;
    // Inside Student.java
    public String getName() { return name; }
    public String getDob() { return dob; }
    public int getSemester() { return semester; }
    public int getComputerNetwork() { return computerNetwork; }
    public int getOperatingSystem() { return operatingSystem; }
    public int getComputerEthics() { return computerEthics; }
    public int getComputerOrganization() { return computerOrganization; }
    public int getOop() { return oop; }
    public int getTotalMarks() { return totalMarks; }
    public double getPercentage() { return percentage; }
    public String getResult() { return result; }
    public String getReview() { return review; }
    // Marks for 5 subjects
    private int computerNetwork;
    private int operatingSystem;
    private int computerEthics;
    private int computerOrganization;
    private int oop;

    // Result details
    private int totalMarks;
    private double percentage;
    private String result; // Pass or Fail
    private String review; // Remarks

    // Constructor
    public Student(String name, String dob, int semester, String lcNumber,
                   int computerNetwork, int operatingSystem, int computerEthics,
                   int computerOrganization, int oop) {
        super(name, dob, semester); // Call srms.model.Person constructor
        this.lcNumber = lcNumber;
        this.computerNetwork = computerNetwork;
        this.operatingSystem = operatingSystem;
        this.computerEthics = computerEthics;
        this.computerOrganization = computerOrganization;
        this.oop = oop;
        calculateResult(); // Calculate result automatically
    }

    // Method to calculate total, percentage, pass/fail and review
    private void calculateResult() {
        totalMarks = computerNetwork + operatingSystem + computerEthics
                + computerOrganization + oop;
        percentage = totalMarks / 5.0;

        // Pass if all subjects >= 40
        if (computerNetwork >= 40 && operatingSystem >= 40 && computerEthics >= 40
                && computerOrganization >= 40 && oop >= 40) {
            result = "Pass";
        } else {
            result = "Fail";
        }

        // Simple review based on percentage
        if (percentage >= 80) review = "Excellent";
        else if (percentage >= 60) review = "Good";
        else if (percentage >= 40) review = "Average";
        else review = "Needs Improvement";
    }

    // Method to display full student report
    public void displayReport() {
        displayBasicInfo(); // Call method from srms.model.Person class
        System.out.println("LC Number: " + lcNumber);
        System.out.println("Marks:");
        System.out.println("  Computer Network: " + computerNetwork);
        System.out.println("  Operating System: " + operatingSystem);
        System.out.println("  Computer Ethics: " + computerEthics);
        System.out.println("  Computer Organization: " + computerOrganization);
        System.out.println("  OOP: " + oop);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Result: " + result);
        System.out.println("Review: " + review);
        System.out.println("=================================");

    }
}