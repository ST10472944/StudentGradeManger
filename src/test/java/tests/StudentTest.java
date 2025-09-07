/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tests;

import com.mycompany.studentgrademanager.Person;
import com.mycompany.studentgrademanager.Student;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author 27788
 */
public class StudentTest {
    
    private final String[] TEST_SUBJECTS = {"Math", "Science", "English"};
    
    @Test
    public void testCalculateAverage() {
        Student student = new Student(1, "John", "Doe", TEST_SUBJECTS);
        
        // Add grades: Math: 80, 100; Science: 90; English: 70, 80
        student.addGrade("Math", 80);
        student.addGrade("Math", 100);
        student.addGrade("Science", 90);
        student.addGrade("English", 70);
        student.addGrade("English", 80);
        
        // (80+100+90+70+80)/5 = 84.0
        assertEquals("Average calculation is incorrect", 84.0, student.calculateAverage(), 0.01);
    }
    
    @Test
    public void testCalculateSubjectAverage() {
        Student student = new Student(2, "Jane", "Smith", TEST_SUBJECTS);
        
        // Add grades for Math only
        student.addGrade("Math", 70);
        student.addGrade("Math", 90);
        student.addGrade("Math", 80);
        
        // (70+90+80)/3 = 80.0
        assertEquals("Math average calculation is incorrect", 80.0, student.calculateSubjectAverage("Math"), 0.01);
        
        // No grades for Science should return 0
        assertEquals("Science average should be 0 when no grades are present", 0, student.calculateSubjectAverage("Science"), 0.01);
    }
    
    @Test
    public void testAddGrade() {
        Student student = new Student(3, "Bob", "Johnson", TEST_SUBJECTS);
        
        // Add a valid grade
        assertTrue("Adding a valid grade should return true", student.addGrade("Math", 85));
        
        // Try to add a grade for a non-existent subject
        assertFalse("Adding a grade for a non-existent subject should return false", student.addGrade("History", 85));
    }
    
    @Test
    public void testInheritance() {
        Student student = new Student(4, "Alice", "Williams", TEST_SUBJECTS);
        
        // Test that Student is a subclass of Person
        assertTrue("Student should inherit from Person", student instanceof Person);
        
        // Test inherited methods
        assertEquals("Inherited getName method should work", "Alice", student.getName());
        assertEquals("Inherited getSurname method should work", "Williams", student.getSurname());
    }
}