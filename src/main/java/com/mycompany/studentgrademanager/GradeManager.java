package com.mycompany.studentgrademanager;

import java.util.Scanner;

public class GradeManager {
    private Student[] students;
    private int studentCount;
    private final String[] SUBJECTS = {"Math", "Science", "English"};
    private Scanner scanner;
    
    public GradeManager() {
        students = new Student[50]; // Capacity for 50 students
        studentCount = 0;
        scanner = new Scanner(System.in);
    }
    
    public void addStudent(Student student) {
        if (studentCount < students.length) {
            students[studentCount] = student;
            studentCount++;
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Cannot add more students. Capacity reached.");
        }
    }
    
    public void addGradeToStudent() {
        if (studentCount == 0) {
            System.out.println("No students available. Please add a student first.");
            return;
        }
        
        System.out.println("Enter student ID:");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        
        System.out.println("Available subjects: Math, Science, English");
        System.out.println("Enter subject:");
        String subject = scanner.nextLine();
        
        System.out.println("Enter grade (0-100):");
        int grade = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        if (student.addGrade(subject, grade)) {
            System.out.println("Grade added successfully!");
        } else {
            System.out.println("Failed to add grade. Subject not found or grade limit reached.");
        }
    }
    
    public void generateReport() {
        if (studentCount == 0) {
            System.out.println("No students to display.");
            return;
        }
        
        System.out.println("\n-----------------------------------------------------------------");
        System.out.println("                        CLASS REPORT");
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("%-5s %-15s %-15s", "ID", "Name", "Surname");
        
        // Print subject headers
        for (String subject : SUBJECTS) {
            System.out.printf("%-10s", subject.substring(0, Math.min(10, subject.length())));
        }
        System.out.printf("%-10s%n", "Average");
        
        System.out.println("-----------------------------------------------------------------");
        
        // Print each student's data (Loops)
        for (int i = 0; i < studentCount; i++) {
            if (students[i] == null) continue; // Skip null entries
            
            Student student = students[i];
            System.out.printf("%-5d %-15s %-15s", 
                student.getStudentId(), 
                student.getName(), 
                student.getSurname());
            
            // Print grades for each subject
            for (String subject : SUBJECTS) {
                int[] grades = student.getGradesForSubject(subject);
                if (grades.length > 0) {
                    StringBuilder gradeStr = new StringBuilder();
                    for (int j = 0; j < grades.length; j++) {
                        gradeStr.append(grades[j]);
                        if (j < grades.length - 1) gradeStr.append(",");
                    }
                    System.out.printf("%-10s", gradeStr.toString());
                } else {
                    System.out.printf("%-10s", "N/A");
                }
            }
            
            System.out.printf("%-10.1f%n", student.calculateAverage());
        }
        
        System.out.println("-----------------------------------------------------------------");
        
        // Print class averages for each subject
        System.out.printf("%-5s %-15s %-15s", "", "", "");
        for (String subject : SUBJECTS) {
            double classAvg = calculateClassAverage(subject);
            System.out.printf("%-10.1f", classAvg);
        }
        System.out.printf("%n-----------------------------------------------------------------%n");
    }
    
    public double calculateClassAverage(String subject) {
        if (studentCount == 0) return 0;
        
        double total = 0;
        int count = 0;
        
        for (int i = 0; i < studentCount; i++) {
            if (students[i] == null) continue; // Skip null entries
            
            double avg = students[i].calculateSubjectAverage(subject);
            if (avg > 0) {
                total += avg;
                count++;
            }
        }
        
        return count > 0 ? total / count : 0;
    }
    
    private Student findStudentById(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i] != null && students[i].getStudentId() == id) {
                return students[i];
            }
        }
        return null;
    }
    
    public void run() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n--- Student Grade Manager ---");
            System.out.println("1. Add New Student");
            System.out.println("2. Add Grade for a Student");
            System.out.println("3. Generate Class Report");
            System.out.println("4. Show Class Average for a Subject");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                switch (choice) {
                    case 1:
                        addStudentFromInput();
                        break;
                    case 2:
                        addGradeToStudent();
                        break;
                    case 3:
                        generateReport();
                        break;
                    case 4:
                        showClassAverage();
                        break;
                    case 5:
                        running = false;
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number between 1-5.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }
    
    private void addStudentFromInput() {
        try {
            System.out.println("Enter student ID:");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            System.out.println("Enter student name:");
            String name = scanner.nextLine();
            
            System.out.println("Enter student surname:");
            String surname = scanner.nextLine();
            
            Student student = new Student(id, name, surname, SUBJECTS);
            addStudent(student);
        } catch (Exception e) {
            System.out.println("Invalid input. Please try again.");
            scanner.nextLine(); // Clear invalid input
        }
    }
    
    private void showClassAverage() {
        System.out.println("Available subjects: Math, Science, English");
        System.out.println("Enter subject:");
        String subject = scanner.nextLine();
        
        double avg = calculateClassAverage(subject);
        System.out.printf("Class average for %s: %.1f%n", subject, avg);
    }
    
    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
    
    public static void main(String[] args) {
        GradeManager manager = new GradeManager();
        try {
            manager.run();
        } finally {
            manager.close();
        }
    }
}