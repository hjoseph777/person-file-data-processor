package ca.on.humber.lab3;

public class FileDataValidator {
    // Checks if a line from the file is valid
    public static boolean validateLine(String line, int lineNumber) {
        if (line == null || line.trim().isEmpty()) {
            return false; // Ignore empty lines
        }
        
        String[] tokens = line.trim().split("\\s+");
        
        if (tokens.length < 4) {
            System.err.println("Warning: Line " + lineNumber + " is missing stuff: " + line);
            return false;
        }
        
        String role = tokens[0];
        if (!role.equals("Professor") && !role.equals("Student")) {
            System.err.println("Warning: Line " + lineNumber + " has weird role '" + role + "': " + line);
            return false;
        }
        
        if (tokens[1].trim().isEmpty() || tokens[2].trim().isEmpty()) {
            System.err.println("Warning: Line " + lineNumber + " has blank name fields: " + line);
            return false;
        }
        
        return true;
    }
    
    // Pulls out the department or degree, handling spaces if needed
    public static String extractDepartmentOrDegree(String[] tokens) {
        if (tokens.length < 4) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 3; i < tokens.length; i++) {
            if (i > 3) {
                sb.append(" ");
            }
            sb.append(tokens[i]);
        }
        
        return sb.toString().trim();
    }
}
