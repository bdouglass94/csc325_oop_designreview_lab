package com.mycompany.csc325_oop_designreview_lab;

import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
public class MainClass {

    public static void main(String[] args) {
        // ToDo 5: Fix the error
        // ToDo 6: Fix the constructor of the Student class

        // ToDo 7: Create two classes for Freshman and Senior

        // ToDo 8: The senior class should have a minimum of 85 credits

        // ToDo 9: Add a toString method for the Student class
        // ToDo 10: Add a toString method for the Freshman class
        // ToDo 11: Add a toString method for the Senior class

        //Student Instances
        Freshman std1 = new Freshman("James", (short) 20, 12);
        Senior std2 = new Senior("John", (short) 30, 70);

        //Set student Address
        std1.setAddress("1776 Rockville Rd");
        std2.setAddress("1994 Douglass St");

        // ToDo 12: Set the gpa of the student using the scanner and user
        // 			input and then print the output.

        //User input for students GPA
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Freshman GPA: ");
        std1.setGpa(sc.nextDouble());

        System.out.print("Enter Senior GPA: ");
        std2.setGpa(sc.nextDouble());

        // Printing the objects using their toString methods
        System.out.println(std1);
        System.out.println(std2);

        // ToDo 13: add comments and explain your code
    }
}

