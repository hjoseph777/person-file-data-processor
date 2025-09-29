package ca.on.humber.lab3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class PersonFileParser {
    private static final String PEOPLE_FILE_PATH = "/people.txt";
    
    // Reads people.txt and splits into professor and student lists
    public ParseResult parseFile() throws IOException {
        List<ProfessorRecord> professors = new ArrayList<>();
        List<StudentRecord> students = new ArrayList<>();
        
        // Grab the file from resources
        InputStream inputStream = getClass().getResourceAsStream(PEOPLE_FILE_PATH);
        if (inputStream == null) {
            throw new IOException("Can't find people.txt in resources");
        }
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            int lineNumber = 0;
            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                
                if (line.trim().isEmpty()) {
                    continue; // Skip blank lines
                }
                
                if (!FileDataValidator.validateLine(line, lineNumber)) {
                    continue; // Skip bad lines, warnings already shown
                }
                
                // Turn line into an object
                PersonRecord person = parseLine(line, lineNumber);
                if (person instanceof ProfessorRecord) {
                    professors.add((ProfessorRecord) person);
                } else if (person instanceof StudentRecord) {
                    students.add((StudentRecord) person);
                }
            }
        }
        
        return new ParseResult(professors, students);
    }
    
    // Turns a line into a person record
    private PersonRecord parseLine(String line, int lineNumber) {
        String[] tokens = line.trim().split("\\s+");
        
        if (tokens.length < 4) {
            return null; // Shouldn't happen after validation
        }
        
        String role = tokens[0];
        String firstName = tokens[1];
        String lastName = tokens[2];
        String departmentOrDegree = FileDataValidator.extractDepartmentOrDegree(tokens);
        
        try {
            if ("Professor".equals(role)) {
                return new ProfessorRecord(firstName, lastName, departmentOrDegree);
            } else if ("Student".equals(role)) {
                return new StudentRecord(firstName, lastName, departmentOrDegree);
            }
        } catch (Exception e) {
            System.err.println("Warning: Messed up on line " + lineNumber + ": " + e.getMessage());
        }
        
        return null;
    }
    
    // Holds the results of parsing
    public static class ParseResult {
        private final List<ProfessorRecord> professors;
        private final List<StudentRecord> students;
        
        public ParseResult(List<ProfessorRecord> professors, List<StudentRecord> students) {
            this.professors = professors;
            this.students = students;
        }
        
        public List<ProfessorRecord> getProfessors() {
            return professors;
        }
        
        public List<StudentRecord> getStudents() {
            return students;
        }
    }
}
