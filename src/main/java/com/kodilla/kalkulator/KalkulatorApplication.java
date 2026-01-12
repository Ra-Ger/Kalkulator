package com.kodilla.kalkulator;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.*;
import java.lang.*;

@SpringBootApplication
public class KalkulatorApplication {

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("wpisz: \"exit\" aby zakończyć.");
        while(true)
        {
            double firstNumber = 0;
            String arithmeticOperation = "";
            double secoundNumber = 0;

            System.out.println("Wprowadź liczbę: ");
            firstNumber = Execution.typeNumber(scanner);

            System.out.println("Chcesz dodawać (+) czy odejmować? (-)");
            arithmeticOperation = Execution.typeOperator(scanner);

            System.out.println("Wprowadź liczbę: ");
            secoundNumber = Execution.typeNumber(scanner);

            if(arithmeticOperation.equals("-"))
                System.out.println("Wynik: " + Calculator.subtraction(firstNumber,secoundNumber));
            else if (arithmeticOperation.equals("+"))
                System.out.println("Wynik: " + Calculator.addition(firstNumber,secoundNumber));
        }
    }
}
