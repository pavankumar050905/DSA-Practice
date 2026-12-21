// LeetCode/GFG - Sum of Highest and Lowest Frequency
// Topic: Arrays, HashMap, Frequency Counting
// Time Complexity: O(n) expected
// Space Complexity: O(n)

import java.util.*;

class Solution {
    public int sumHighestAndLowestFrequency(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int max = 0;
        int min = nums.length;

        for (int freq : map.values()) {
            max = Math.max(max, freq);
            min = Math.min(min, freq);
        }

        return max + min;
    }
}
