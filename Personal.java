package com.mycompany.selfinformation;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hailan x6
 */
public class Personal {
    String name;
    int age;
    String section;

     void displayInfo() {
        System.out.println("----- INTRODUCE YOURSELF ------\n");
        System.out.println("Hi, My name is " + name + ".");
        System.out.print("I am " + age);
        System.out.print(" years old");
        System.out.println(" from " + section + ".");
        System.out.println("\n-------------------------------\n");
    }
}
