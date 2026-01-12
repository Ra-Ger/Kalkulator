package com.kodilla.kalkulator;

public class Calculator
{
    public static double addition(double firstNumber, double secoundNumber)
    {
        return firstNumber + secoundNumber;
    }

    public static double subtraction(double firstNumber, double secoundNumber)
    {
        return firstNumber - secoundNumber;
    }

    public static boolean isNumeric(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(text);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}


