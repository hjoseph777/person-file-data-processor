package ca.on.humber.lab3;

//Purpose: Extends PersonRecord with department-specific field.
public class ProfessorRecord extends PersonRecord {
    private String department;
    
    public ProfessorRecord(String firstName, String lastName, String department) {
        super(firstName, lastName);
        this.department = department;
    }
    
    public String getDepartment() {
        return department;
    }
    
    @Override
    public String toString() {
        return "Professor: " + firstName + " " + lastName + ", " + department;
    }
}
