package com.ashish;

import com.ashish.service.CalculatorService;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        CalculatorService calculatorService = new CalculatorService();
        System.out.println("Enter First Number");
        Scanner sc = new Scanner(System.in);
        double a=sc.nextDouble();
        System.out.println("Enter Second Number");
        double b=sc.nextDouble();

        double multiply = calculatorService.multiply(a, b);
        System.out.println("Multiplication of "+a+"and "+b+" is "+multiply);
        double divide = calculatorService.divide(a, b);
        System.out.println("Division of "+a+"and "+b+" is "+divide);


    }
}