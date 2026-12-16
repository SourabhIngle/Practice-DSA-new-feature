package com.practice.developskill.dsa;

public class CountLetters {
    public static void main(String[] args) {
        int[] count = new int[26];
        String word = "banana";
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
//            count[ch - 'a']++;
            System.out.println(count[ch - 'a']++);
            System.out.println();
        }

        for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                System.out.println((char) ('a' + i) + " = " + count[i]);
            }
        }
    }
}