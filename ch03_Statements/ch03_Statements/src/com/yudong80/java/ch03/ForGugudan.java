package com.yudong80.java.ch03;

public class ForGugudan {
    public static void main(String[] args) {
        // 구구단
        int dan = 2;
        int i = 1;
        

        while(i <= 9) {
            System.out.println(dan + " * " + i + " = " + dan * i);
            i++;
            if (i == 10 & dan <=8) {
                dan++;
                i = 1;
            } 
        }
        
    }
}
