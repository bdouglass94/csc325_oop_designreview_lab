package com.mycompany.csc325_oop_designreview_lab;

// Senior inherits Student
public class Senior extends Student {
    private int credits;

    // Senior constructor
    public Senior(String name, short age, int credits) {
        super(name, age);
        setCredits(credits);
    }

    //Implement getters and setters
    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 85) {
            this.credits = 85;
        } else {
            this.credits = credits;
        }
    }

    //Added toString method
    @Override
    public String toString() {
        return "Senior { Name: " + getName() + ", Age: " + getAge() + ", Address: " + getAddress() + ", GPA: " + getGpa() + ", Credits: " + credits + " }";
    }
}