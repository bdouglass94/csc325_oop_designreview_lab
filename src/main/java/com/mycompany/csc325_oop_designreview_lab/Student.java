/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */

// ToDo 1: Make this class a child of Human
// Student inherits from Human
public class Student extends Human {
    private String address;
    private double gpa;

    // ToDo 2: Fix the resulting errors
    // The constructor needs to call the parent class constructor and implement abstract methods from Human
    public Student(String name, short age) {
        super(name, age);
    }

    // Add GPA field and create setters and getters
    // ToDo 3: Add a field for GPA and create a setter and a getter
    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String getAddress() {
        return address;
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    //Added toString method
    @Override
    public String toString() {
        return "Student { Name: " + getName() + ", Age: " + getAge() + ", Address: " + address + ", GPA: " + gpa + " }";
    }
    // ToDo 4: Add comments to your code
}
