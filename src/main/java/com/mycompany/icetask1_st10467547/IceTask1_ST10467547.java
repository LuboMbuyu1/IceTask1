/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask1_st10467547;

import java.util.Scanner;
import java.lang.Math;
/**
 *
 * @author lab_services_student
 */
public class IceTask1_ST10467547 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter Student Full Name: ");
        String sName = input.nextLine();

        System.out.print("Enter Student Number: ");
        String sNumber = input.nextLine();

        System.out.print("Enter Number of Modules Registered: ");
        int iModules = input.nextInt();

        System.out.print("Enter Cost Per Module: ");
        double dModule = input.nextDouble();

        System.out.print("Enter Number of Years You Plan to Study: ");
        int dNumYears = input.nextInt();

        
        double dTTotal = iModules * dModule;
        double dFee = dTTotal * 0.10; 
        double dFAmount = dTTotal + dFee;
        double dPTotalCost = dFAmount * dNumYears;        
        

        System.out.println("**************************************");
        System.out.println("\t  FEE SUMMARY ");
        System.out.println("************************************");
        System.out.println("\t   STUDENT DETAILS");
        System.out.println("************************************");
        System.out.println("Student Name: " + sName);
        System.out.println("Student Number: " + sNumber);
        
        System.out.println("************************************");
        System.out.println("\t  MODULE DETAILS");
        System.out.println("************************************");

        System.out.println("Modules Registered: " + iModules);
        System.out.printf("Cost Per Module:  R", dModule);
        System.out.printf("Tuition Total:  R", dTTotal);
        System.out.printf("Registration Fee (10%%): R ", dFee);
        System.out.printf("Final Amount Payable (Per Year): R", dFAmount);
        
        System.out.println("************************************");
        System.out.println("\t  FEE PROJECTION");
        System.out.println("************************************");

        System.out.println("Number of Years: " + dNumYears);
        System.out.printf("Projected Total Study Cost: R ", dPTotalCost);
        
        System.out.println("************************************");
        System.out.println("Thank you for choosing Westville University");
        System.out.println("************************************");
    }
}
