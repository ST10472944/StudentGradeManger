/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentgrademanager;

/**
 *
 * @author 27788
 */
public class Student extends Person {
    private int studentId;
    private String[] subjects;
    private int[][] grades; // 2D array for grades (Advanced arrays)
    private int[] gradeCounts; // Track how many grades per subject
    
    // Constructor
    public Student(int studentId, String name, String surname, String[] subjects) {
        super(name, surname); // Call to parent constructor
        this.studentId = studentId;
        this.subjects = subjects;
        this.grades = new int[subjects.length][10]; // Up to 10 grades per subject
        this.gradeCounts = new int[subjects.length];
    }
    
    // Add a grade for a specific subject
    public boolean addGrade(String subject, int grade) {
        for (int i = 0; i < subjects.length; i++) {
            if (subjects[i].equals(subject)) {
                if (gradeCounts[i] < 10) { // Check if we have space for more grades
                    grades[i][gradeCounts[i]] = grade;
                    gradeCounts[i]++;
                    return true;
                }
            }
        }
        return false;
    }
    
    // Calculate overall average for the student
    public double calculateAverage() {
        int total = 0;
        int count = 0;
        
        for (int i = 0; i < subjects.length; i++) {
            for (int j = 0; j < gradeCounts[i]; j++) {
                total += grades[i][j];
                count++;
            }
        }
        
        return count > 0 ? (double) total / count : 0;
    }
    
    // Calculate average for a specific subject
    public double calculateSubjectAverage(String subject) {
        for (int i = 0; i < subjects.length; i++) {
            if (subjects[i].equals(subject)) {
                if (gradeCounts[i] == 0) return 0;
                
                int total = 0;
                for (int j = 0; j < gradeCounts[i]; j++) {
                    total += grades[i][j];
                }
                return (double) total / gradeCounts[i];
            }
        }
        return 0;
    }
    
    // Getters
    public int getStudentId() {
        return studentId;
    }
    
    public String[] getSubjects() {
        return subjects;
    }
    
    public int[] getGradesForSubject(String subject) {
        for (int i = 0; i < subjects.length; i++) {
            if (subjects[i].equals(subject)) {
                int[] result = new int[gradeCounts[i]];
                System.arraycopy(grades[i], 0, result, 0, gradeCounts[i]);
                return result;
            }
        }
        return new int[0];
    }
    
    public String getGradeSummary() {
        StringBuilder summary = new StringBuilder();
        for (int i = 0; i < subjects.length; i++) {
            summary.append(subjects[i]).append(": ");
            for (int j = 0; j < gradeCounts[i]; j++) {
                summary.append(grades[i][j]);
                if (j < gradeCounts[i] - 1) summary.append(", ");
            }
            summary.append(" | ");
        }
        return summary.toString();
    }
}
