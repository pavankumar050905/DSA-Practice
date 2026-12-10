// LeetCode 1480 - Running Sum of 1D Array
// Topic: Arrays
// Time Complexity: O(n)
// Space Complexity: O(n)

class Solution {
    public int[] runningSum(int[] nums) {
        int[] runningSum = new int[nums.length];
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            runningSum[i] = sum;
        }

        return runningSum;
    }
}
