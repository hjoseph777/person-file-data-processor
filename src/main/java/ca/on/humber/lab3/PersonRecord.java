package ca.on.humber.lab3;
//Purpose: Abstract base class with common fields for all records.

import java.io.Serializable;

public abstract class PersonRecord implements Serializable {
    protected String firstName;
    protected String lastName;
    
    public PersonRecord(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
