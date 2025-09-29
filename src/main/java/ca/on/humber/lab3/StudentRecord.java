package ca.on.humber.lab3;

public class StudentRecord extends PersonRecord {
    private String degree;
    
    public StudentRecord(String firstName, String lastName, String degree) {
        super(firstName, lastName);
        this.degree = degree;
    }
    
    public String getDegree() {
        return degree;
    }
    
    // Custom print format for student
    @Override
    public String toString() {
        return "Student: " + firstName + " " + lastName + ", " + degree;
    }
}
