package com.yudong80.java.ch03;

import java.util.Scanner;

public class Gugudan {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("몇 단?");

        int dan = s.nextInt();

        if(dan < 2 || dan > 9) {
            System.out.println("구구단은 2단부터 9단까지만 선택할 수 있습니다. 프로그램을 종료합니다.");

            s.close();
            return;
        }
        // 구구단 출력
        int i = 0;
        for(i = 1; i <= 9; i++) {
            System.out.println(dan + " * " + i + " = " + dan * i);
        
        }

        // 스캐너 닫기
        s.close();
    }
    

}
