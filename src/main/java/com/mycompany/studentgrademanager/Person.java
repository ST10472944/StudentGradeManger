/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentgrademanager;

/**
 *
 * @author 27788
 */
public class Person {
    private String name;
    private String surname;
    
    // Constructor
    public Person(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }
    
    // Getters and Setters (Information Hiding)
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getSurname() {
        return surname;
    }
    
    public void setSurname(String surname) {
        this.surname = surname;
    }
    
    @Override
    public String toString() {
        return name + " " + surname;
    }
}
