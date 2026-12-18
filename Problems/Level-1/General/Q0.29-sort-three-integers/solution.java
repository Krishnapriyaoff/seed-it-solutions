/**
 * Problem: Q0.29 - Sort Three Integers
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      int a= sc.nextInt();
      int b=sc.nextInt();
      int c=sc.nextInt();
      if(a>b){
        int temp=a;
        a=b;
        b=temp;
         }
      if(a>c){
        int temp=a;
        a=c;
        c=temp;
        }
      if (b>c){
        int temp=b;
          b=c;
          c=temp;
      }
    System.out.println(a + " " + b +" "+ c);
}
}
