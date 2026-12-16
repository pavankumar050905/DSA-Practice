// LeetCode 1838 - Frequency of the Most Frequent Element
// Topic: Arrays, Sorting, Sliding Window
// Time Complexity: O(n log n) due to sorting
// Space Complexity: O(1) auxiliary space (excluding sorting implementation)

import java.util.Arrays;

class Solution {
    public int maxFrequency(int[] nums, int k) {
        int maxfreq = 1;
        int left = 0;
        long sum = 0;

        Arrays.sort(nums);

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];

            while ((long) nums[right] * (right - left + 1) - sum > k) {
                sum -= nums[left];
                left++;
            }

            maxfreq = Math.max(maxfreq, right - left + 1);
        }

        return maxfreq;
    }
}
