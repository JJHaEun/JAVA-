package com.yudoung80.java.ch04;

import java.util.Scanner;

public class EventoddNumbersV2 {

    public static boolean isEvent(int num) {
        return num % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner s =  new Scanner(System.in);

        while(true) {
            System.out.println("[짝수 홀수 판별기] 숫자를 입력하세요.");
            int num = s.nextInt();

            if(num < 0) {
                break;
            }

            if(isEvent(num)) {
                System.out.println(num + "은 짝수입니다.");
            } else {
                System.out.println(num + "은 홀수입니다.");
            }
        }
        System.out.println("프로그램이 종료되었습니다.");
        s.close();
    }
}
