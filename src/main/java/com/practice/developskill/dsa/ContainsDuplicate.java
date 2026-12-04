package com.practice.developskill.dsa;

import java.util.HashSet;

//solve Contains Duplicate (return true if any number appears twice). Hint: use a HashSet.
//Send me your code, and I will review it first, then fix your own logic instead of rewriting it.
public class ContainsDuplicate {

    private static boolean containsDuplicate(int[] ints) {
        HashSet<Integer> duplicate = new HashSet<>();
        for (int i = 0; i < ints.length; i++) {
            if (!duplicate.add(ints[i])) {
                return true;
            }
        }
        return false;

    }

    public static void main(String[] args) {

        System.out.println(containsDuplicate(new int[]{2, 1, 6, 3, 4, 8, 5})); // false
        System.out.println(containsDuplicate(new int[]{2, 1, 6, 3, 2}));       // true
        System.out.println(containsDuplicate(new int[]{}));                    // false (empty)
        System.out.println(containsDuplicate(new int[]{7}));      }
}
