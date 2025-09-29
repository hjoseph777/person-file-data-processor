package ca.on.humber.lab3;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;

public class ApplicationMainApp {
    
    public static void main(String[] args) {
        try {
            // Kick off the file parsing
            PersonFileParser parser = new PersonFileParser();
            PersonFileParser.ParseResult result = parser.parseFile();
            
            List<ProfessorRecord> professors = result.getProfessors();
            List<StudentRecord> students = result.getStudents();
            
            // Show professors
            System.out.println("Professors:");
            for (ProfessorRecord professor : professors) {
                System.out.println(professor.toString());
            }
            
            // Show students
            System.out.println();
            System.out.println("Students:");
            for (StudentRecord student : students) {
                System.out.println(student.toString());
            }
            
            // Save to files
            serializeProfessors(professors);
            serializeStudents(students);
            
            System.out.println();
            System.out.println("Serialization done!");
            System.out.println("Files saved in resources: professors.ser and students.ser");
            
        } catch (IOException e) {
            System.err.println("Oops, error with people.txt: " + e.getMessage());
            System.exit(1);
        }
    }
    
    // Saves professors list to a file
    private static void serializeProfessors(List<ProfessorRecord> professors) throws IOException {
        String path = "src/main/resources/professors.ser";
        try (FileOutputStream fileOut = new FileOutputStream(path);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            
            out.writeObject(professors);
            System.out.println("Saved " + professors.size() + " professors to " + path);
            
        } catch (IOException e) {
            System.err.println("Trouble saving professors: " + e.getMessage());
            throw e;
        }
    }
    
    // Saves students list to a file
    private static void serializeStudents(List<StudentRecord> students) throws IOException {
        String path = "src/main/resources/students.ser";
        try (FileOutputStream fileOut = new FileOutputStream(path);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            
            out.writeObject(students);
            System.out.println("Saved " + students.size() + " students to " + path);
            
        } catch (IOException e) {
            System.err.println("Trouble saving students: " + e.getMessage());
            throw e;
        }
    }
}
