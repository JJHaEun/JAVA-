package com.yudong80.java.ch03;

public class DoWhileBasic {
    public static void main(String[] args) {
        String[] planets = {"수성", "금성", "지구", "화성", "목성", "토성"};

        int i = 0;
        do {
            String dest = planets[i];

            System.out.println(dest + " 우주여행");
            i++;

        } while(i < planets.length);
    }
}
