/**
 * Problem: Q0.271 - Print Duplicate Characters in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-29
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str=sc.nextLine().toLowerCase();

        int[]count=new int[256];

        for(int i=0;i<str.length();i++){
          char ch=str.charAt(i);

          if(ch!=' '){
            count[ch]++;
          }
        }
        boolean[]printed=new boolean[256];
        for(int i=0;i<str.length();i++){
          char ch =str.charAt(i);

          if (ch!=' '&&count[ch]>1&&!
             printed[ch]){
            System.out.print(ch+" ");
            printed[ch]=true;
             }
        }
        sc.close();
    }
}
