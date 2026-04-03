package com.mycompany.csc325_oop_designreview_lab;

import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
public class MainClass {

    public static void main(String[] args) {

        //Student Instances
        Freshman std1 = new Freshman("James", (short) 20, 12);
        Senior std2 = new Senior("John", (short) 30, 90);

        //Set student Address
        std1.setAddress("1776 Rockville Rd");
        std2.setAddress("1994 Douglass St");

        //User input for students GPA
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Freshman GPA: ");
        std1.setGpa(sc.nextDouble());

        System.out.print("Enter Senior GPA: ");
        std2.setGpa(sc.nextDouble());

        // Printing the objects using their toString methods
        System.out.println(std1);
        System.out.println(std2);
    }
}

