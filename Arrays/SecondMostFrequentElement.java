// Second Most Frequent Element
// Topic: Arrays, Sorting, Frequency Counting
// Time Complexity: O(n^2) due to nested loops
// Space Complexity: O(1) auxiliary space (excluding sorting implementation)

import java.util.Arrays;

class Solution {
    public int secondMostFrequentElement(int[] nums) {
        int max = 0;
        int first = -1;
        int second = 0;
        int secondele = -1;

        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int count = 0;

            for (int j = 0; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }

            if (count > max) {
                second = max;
                secondele = first;
                max = count;
                first = nums[i];
            } else if (count > second && count < max) {
                second = count;
                secondele = nums[i];
            } else if (count == second && second < max) {
                if (secondele == -1 || nums[i] < secondele) {
                    secondele = nums[i];
                }
            }
        }

        return secondele;
    }
}
