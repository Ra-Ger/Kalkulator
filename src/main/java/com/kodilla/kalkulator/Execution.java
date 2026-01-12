package com.kodilla.kalkulator;

import java.util.*;
import java.lang.*;

public class Execution
{
    public static double typeNumber(Scanner scanner)
    {

        String inputText = scanner.nextLine();

        while(!Calculator.isNumeric(inputText) && !inputText.equals("exit"))
        {
            System.out.println("wpisz jakąś liczbę używając kropki (.) jako separatora dla liczb zmiennoprzecinkowych");
            inputText = scanner.nextLine();
        }

        if(inputText.equals("exit"))
        {
            System.exit(0);
        }

        return Double.parseDouble(inputText);
    }

    public static String typeOperator(Scanner scanner)
    {

        String inputText = scanner.nextLine();

        while(!inputText.equals("-") && !inputText.equals("+") && !inputText.equals("exit"))
        {
            System.out.println("Niestety nie obsługujemy takich operacji. Wpisz proste + lub -");
            inputText = scanner.nextLine();
        }

        if(inputText.equals("exit"))
        {
            System.exit(0);
        }

        return inputText;
    }
}
