package org.example;

import java.lang.Math;
import static java.lang.Math.*;
public class Main {
    public static void main(String[] args) {

    }


    public static double[] f1(float x, float y, float z) {
        double a = 2 * Math.sin(x) + (Math.sqrt(Math.abs(y))) / (1 + Math.log(x));
        double b = Math.log(1 + x) + (Math.sqrt(Math.abs(y)) * Math.abs(z)) + y + z;
        return new double[]{a, b};
    }
   public static double f2(int x){
        if (x == 3 || x == -1){
           throw new IllegalArgumentException();
       }
        return (Math.sqrt(x)/Math.sqrt(x - 3)) + (0.5 * x);
   }
    public static double f3(int h){
        if (h < 0){
            throw new IllegalArgumentException();
        }
        return pow(2*h/9.8, 0.5);
    }

    public static boolean f4IsHappy(int number) {
        String ticketStr = String.format("%06d", number); // Дополняем нулями до 6 цифр
        int sumFirstHalf = 0;
        int sumSecondHalf = 0;
        for (int i = 0; i < 3; i++) {
            sumFirstHalf += Character.getNumericValue(ticketStr.charAt(i));
        }
        for (int i = 3; i < 6; i++) {
            sumSecondHalf += Character.getNumericValue(ticketStr.charAt(i));
        }
        return sumFirstHalf == sumSecondHalf;
    }
    public static String f5Trans(int number, int base) {
        if (base < 2 || base > 16) {
            throw new IllegalArgumentException();
        }
        if (number == 0) {
            return "0";
        }
        StringBuilder result = new StringBuilder();
        String[] letters = {"A", "B", "C", "D", "E", "F"};
        while (number != 0) {
            int remainder = number % base;
            if (remainder <= 9) {
                result.insert(0, remainder);
            } else {
                result.insert(0, letters[remainder - 10]);
            }
            number /= base;
        }
        return result.toString();
    }


    }


