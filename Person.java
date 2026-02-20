package srms.model;

public class Person {

    // Basic details of a person
    protected String name;
    protected String dob;   // Date of Birth
    protected int semester;

    // Constructor (runs automatically when object is created)
    public Person(String name, String dob, int semester) {
        this.name = name;
        this.dob = dob;
        this.semester = semester;
    }

    // Method to display basic details
    public void displayBasicInfo() {
        System.out.println("Name: " + name);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Semester: " + semester);
    }
}
