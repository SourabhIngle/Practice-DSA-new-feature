package com.practice.developskill.dsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// Problem: Two Sum. Given an array and a target,
// return the indexes of the two numbers that add up to the target.
public class TwoSum {

    private static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) {
                System.out.println("First number : " + nums[i] + " \nSecond number : " + need);
                return new int[]{seen.get(need), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{};
    }


    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{16,0, 7, 11, -2}, 11)));

    }


}
