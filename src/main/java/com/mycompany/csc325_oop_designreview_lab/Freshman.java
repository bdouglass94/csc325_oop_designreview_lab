package com.mycompany.csc325_oop_designreview_lab;

//Freshman inherits Student
public class Freshman extends Student {
    private int credits;

    //Freshman constructor is created
    public Freshman(String name, short age, int credits) {
        super(name, age);
        this.credits = credits;
    }

    //Implement getters and setters
    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    //Added toString method
    @Override
    public String toString() {
        return "Freshman { Name: " + getName() + ", Age: " + getAge() + ", Address: " + getAddress() + ", GPA: " + getGpa() + ", Credits: " + credits + " }";
    }
}
