package com.practice.developskill.dsa;

import java.util.*;

// Valid Anagram: return true if both strings contain the same letters with the same number of times each,

// in any order. Otherwise, return false.
public class ValidAnagram {

    //Using alphabets array
    private static boolean validAnagramArray(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        int[] count = new int[26];
        String a = first.toLowerCase();
        String b = second.toLowerCase();

        for (int i = 0; i < first.length(); i++) { //llsten and silent
            ++count[a.charAt(i) - 'a'];
            --count[b.charAt(i) - 'a'];
        }

        for (int i = 0; i < count.length; i++) {
            if (count[i] != 0) {
                return false;
            }
        }
        return true;
    }

    //Using hashmap
    private static boolean validAnagramHashmap(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        Map<Character, Integer> existence = new HashMap<>();
        String a = first.toLowerCase();
        String b = second.toLowerCase();

        for (int i = 0; i < first.length(); i++) { //listen and silent

            existence.merge(a.charAt(i), 1, Integer::sum);
            existence.merge(b.charAt(i), -1, Integer::sum);

        }
        return existence.values().stream().allMatch(v -> v == 0);

    }

//    Task 3: Group Anagrams
//    Problem: ["eat","tea","tan","ate","nat","bat"] becomes [["eat","tea","ate"],["tan","nat"],["bat"]].

    private static ArrayList<List<String>> groupAnagrams() {
        List<String> list = Arrays.asList("eat", "tea", "tan", "ate", "nat", "bat");

        Map<String, List<String>> group = new HashMap<>();
        for (String word : list) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);

            group.computeIfAbsent(key, v -> new ArrayList<>()).add(word);

        }
        return new ArrayList<>(group.values());
    }




    public static void main(String[] args) {
        System.out.println("Using by array to identify anagrams");          // true
        System.out.println(validAnagramArray("listen", "silent"));          // true
        System.out.println(validAnagramArray("Listen", "Silent"));          // true (capitals)
        System.out.println(validAnagramArray("rat", "car"));                // false
        System.out.println(validAnagramArray("aab", "abb"));                // false (counts differ)
        System.out.println(validAnagramArray("listfffffen", "sileffffnt")); // false (length differs)
        System.out.println(validAnagramArray("", ""));                      // true (both empty)
        System.out.println("\n");

        System.out.println("Using map to identify anagrams");                      // true (both empty)
        System.out.println(validAnagramHashmap("listen", "silent"));          // true
        System.out.println(validAnagramHashmap("Listen", "Silent"));          // true (capitals)
        System.out.println(validAnagramHashmap("rat", "car"));                // false
        System.out.println(validAnagramHashmap("aab", "abb"));                // false (counts differ)
        System.out.println(validAnagramHashmap("listfffffen", "sileffffnt")); // false (length differs)
        System.out.println(validAnagramHashmap("", ""));                      // true (both empty)
        System.out.println("\n");


        System.out.println("Group of anagrams");                      // true (both empty)
        System.out.println(groupAnagrams());
    }

}
