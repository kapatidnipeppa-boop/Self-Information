/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.selfinformation;
import java.util.Scanner;
/**
 *
 * @author hailan x6
 */
public class SelfInformation {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        Personal student = new Personal();


        System.out.println("Enter your name: ");
        student.name = sc.nextLine();

        System.out.println("Enter your age: ");
        student.age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your section: ");
        student.section = sc.nextLine();
            

        student.displayInfo();

        sc.close();


        
    }
}
