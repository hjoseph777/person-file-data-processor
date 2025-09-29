# Person File Data Processor – Java I/O Streams & Serialization Demo

## Project Details
- Author: Harry Joseph
- Course: Data Structures & Algorithms - CPAN-211-RNA
- Created: 2025-09-29
- Platform: Java 21 LTS + Maven
- Build Tool: Apache Maven 3.6.3+
- IDE: VS Code with Java Extension Pack
- Concepts Demonstrated: I/O Streams, File Processing, Object Serialization, Inheritance, Validation

## Overview
The Person File Data Processor demonstrates core Java I/O operations using streams and files. The project showcases how to read structured data from text files, parse and validate input, create objects using inheritance, and serialize collections to binary files.

## 📥 Quick Download

**Get the complete project instantly:**

[![Download Person File Data Processor](https://img.shields.io/badge/Download-person--file--data--processor.zip-blue?style=for-the-badge&logo=download)](https://github.com/hjoseph777/person-file-data-processor/releases/download/v1/person-file-data-processor.zip)

*Complete Java 21 Maven project with I/O streams and serialization demo ready to run*

## 🎓 Quick Start

## Important: Where your core I/O code lives
- The abstract base class is in [`src/main/java/ca/on/humber/lab3/PersonRecord.java`](src/main/java/ca/on/humber/lab3/PersonRecord.java) with common person properties
- Professor implementation is in [`src/main/java/ca/on/humber/lab3/ProfessorRecord.java`](src/main/java/ca/on/humber/lab3/ProfessorRecord.java) with department field
- Student implementation is in [`src/main/java/ca/on/humber/lab3/StudentRecord.java`](src/main/java/ca/on/humber/lab3/StudentRecord.java) with degree field
- File parsing logic is in [`src/main/java/ca/on/humber/lab3/PersonFileParser.java`](src/main/java/ca/on/humber/lab3/PersonFileParser.java) with stream-based file reading
- Input validation is in [`src/main/java/ca/on/humber/lab3/FileDataValidator.java`](src/main/java/ca/on/humber/lab3/FileDataValidator.java) with comprehensive data validation
- The main application is in [`src/main/java/ca/on/humber/lab3/ApplicationMainApp.java`](src/main/java/ca/on/humber/lab3/ApplicationMainApp.java) demonstrating I/O operations

## Project Explorer
An interactive, collapsible view of the codebase. Click file names to explore the implementation.

<details open>
   <summary><strong>src/main/java/ca/on/humber/lab3/ – Core Application Classes</strong></summary>

   - 📁 <strong>ca.on.humber.lab3</strong>
      - 👤 [`PersonRecord.java`](src/main/java/ca/on/humber/lab3/PersonRecord.java) – **Abstract base class for all person records**
      - 🎓 [`ProfessorRecord.java`](src/main/java/ca/on/humber/lab3/ProfessorRecord.java) – **Professor records with department field**
      - 📚 [`StudentRecord.java`](src/main/java/ca/on/humber/lab3/StudentRecord.java) – **Student records with degree field**
      - 📊 [`PersonFileParser.java`](src/main/java/ca/on/humber/lab3/PersonFileParser.java) – **File parsing with stream-based I/O**
      - ✅ [`FileDataValidator.java`](src/main/java/ca/on/humber/lab3/FileDataValidator.java) – **Input validation and error handling**
      - 🏫 [`ApplicationMainApp.java`](src/main/java/ca/on/humber/lab3/ApplicationMainApp.java) – **Main application with serialization**
</details>

<details>
   <summary><strong>src/main/resources/ – Data Files</strong></summary>

   - 📁 <strong>resources</strong>
      - 📄 [`people.txt`](src/main/resources/people.txt) – Input data with professor and student records
      - 💾 [`professors.ser`](src/main/resources/professors.ser) – Serialized professor objects
      - 💾 [`students.ser`](src/main/resources/students.ser) – Serialized student objects
</details>

<details>
   <summary><strong>src/test/java/ca/on/humber/lab3/ – Unit Tests</strong></summary>

   - 📁 <strong>test/ca.on.humber.lab3</strong>
      - 🧪 [`AppTest.java`](src/test/java/ca/on/humber/lab3/AppTest.java) – JUnit test suite
</details>

<details>
   <summary><strong>Configuration & Build Files</strong></summary>

   - ⚙️ [`pom.xml`](pom.xml) – Maven configuration with Java dependencies
   - 📁 <strong>target/</strong> – Compiled classes and build artifacts
   - 📝 [`README.md`](README.md) – Documentation (this file)
</details>

## File Structure

```text
person-file-data-processor/
├── 📁 src/                                      # Source code directory
│   ├── 📁 main/java/ca/on/humber/lab3/          # Main application package
│   │   ├── 👤 PersonRecord.java                 # Abstract base class
│   │   ├── 🎓 ProfessorRecord.java              # Professor implementation
│   │   ├── 📚 StudentRecord.java                # Student implementation
│   │   ├── 📊 PersonFileParser.java             # File parsing with streams
│   │   ├── ✅ FileDataValidator.java            # Input validation
│   │   └── 🏫 ApplicationMainApp.java           # Main application
│   │
│   ├── 📁 main/resources/                       # Data files
│   │   ├── 📄 people.txt                        # Input data file
│   │   ├── 💾 professors.ser                    # Serialized professors
│   │   └── 💾 students.ser                      # Serialized students
│   │
│   └── 📁 test/java/ca/on/humber/lab3/          # Test package
│       └── 🧪 AppTest.java                      # JUnit test suite
│
├── 📁 target/                                   # Maven build output
│   ├── 📁 classes/                              # Compiled .class files
│   └── 📁 test-classes/                         # Compiled test files
│
├── ⚙️ pom.xml                                   # Maven project configuration
└── 📝 README.md                                 # Documentation (this file)
```

### Quick Code Reference
| Icon | Type | Class | Purpose |
|------|------|-------|---------|
| 👤 | Abstract | [`PersonRecord.java`](src/main/java/ca/on/humber/lab3/PersonRecord.java) | **Serializable base class with common properties** |
| 🎓 | Concrete | [`ProfessorRecord.java`](src/main/java/ca/on/humber/lab3/ProfessorRecord.java) | **Professor with department field** |
| 📚 | Concrete | [`StudentRecord.java`](src/main/java/ca/on/humber/lab3/StudentRecord.java) | **Student with degree field** |
| 📊 | Parser | [`PersonFileParser.java`](src/main/java/ca/on/humber/lab3/PersonFileParser.java) | **Stream-based file reading and parsing** |
| ✅ | Validator | [`FileDataValidator.java`](src/main/java/ca/on/humber/lab3/FileDataValidator.java) | **Input validation and error handling** |
| 🏫 | Main | [`ApplicationMainApp.java`](src/main/java/ca/on/humber/lab3/ApplicationMainApp.java) | **I/O demonstration with serialization** |
| 🧪 | Test | [`AppTest.java`](src/test/java/ca/on/humber/lab3/AppTest.java) | JUnit test suite |
| ⚙️ | Config | [`pom.xml`](pom.xml) | Maven build configuration |

## Key I/O Concepts Demonstrated

### 1. **File Input Streams** 📥
- Uses `InputStream` and `BufferedReader` for efficient file reading
- Reads from classpath resources using `getResourceAsStream()`
- Proper resource management with try-with-resources pattern
- Line-by-line processing for memory efficiency

### 2. **Object Serialization** 💾
- Implements `Serializable` interface in all data classes
- Uses `ObjectOutputStream` for binary serialization
- Separate serialization files for different object types
- Proper error handling during serialization process

### 3. **Data Validation** ✅
- Comprehensive input validation before object creation
- Token count validation (minimum 4 fields required)
- Role validation (Professor/Student only)
- Handles malformed lines with clear error messages

### 4. **Inheritance & Polymorphism** 🔗
- Abstract `PersonRecord` base class with common properties
- Specialized subclasses for `ProfessorRecord` and `StudentRecord`
- Polymorphic collections storing different person types
- Clean separation of concerns with proper encapsulation

## Complete Program Output

**Live execution results showing file I/O and serialization:**

```
Professors:
Professor: Blaise Pascal, Physics
Professor: Alan Turing, ComputerScience

Students:
Student: Julia Roberts, Masters
Student: Ada Lovelace, PhD
Saved 2 professors to src/main/resources/professors.ser
Saved 2 students to src/main/resources/students.ser

Serialization done!
Files saved in resources: professors.ser and students.ser
```

*✅ **Program Successfully Executed** - Complete I/O demonstration with file reading, parsing, and serialization*

## Input Data Format

### Sample `people.txt` Content:
```
Professor Blaise Pascal Physics
Student Julia Roberts Masters
Professor Alan Turing ComputerScience
Student Ada Lovelace PhD
```

### Data Format Rules:
- Each line starts with role: `Professor` or `Student`
- Followed by: `FirstName LastName Department/Degree`
- Minimum 4 tokens per line required
- Departments/degrees with spaces are supported
- Empty lines are skipped silently
- Invalid lines generate warnings but don't crash the program

## Features

### 🎓 File Processing & I/O
- **Stream-based file reading** from classpath resources
- **Efficient parsing** with proper error handling
- **Validation pipeline** ensuring data integrity
- **Separate collections** for different object types

### 📊 Data Validation & Error Handling
- **Input validation** for all data fields
- **Role verification** (Professor/Student only)
- **Token count checking** (minimum 4 fields)
- **Graceful error recovery** with informative messages
- **Line number tracking** for precise error reporting

### 💾 Object Serialization
- **Binary serialization** using ObjectOutputStream
- **Separate files** for professors and students
- **Resource directory organization** following best practices
- **Comprehensive error handling** for I/O operations

### 🔧 Object-Oriented Design
- **Abstract base class** with common functionality
- **Inheritance hierarchy** for code reuse
- **Polymorphic collections** for flexible data handling
- **Encapsulation** with proper access modifiers

## 🚀 Technical Features

- **Stream API** for efficient file processing
- **Serialization** for persistent storage
- **Validation** for data integrity
- **Inheritance** for code reuse
- **Polymorphism** for flexible data handling