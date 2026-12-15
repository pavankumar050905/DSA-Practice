// Missing Number
// Topic: Arrays
// Time Complexity: O(n^2)
// Space Complexity: O(1)

class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;

        for (int j = 0; j <= n; j++) {
            boolean found = false;

            for (int i = 0; i < n; i++) {
                if (j == nums[i]) {
                    found = true;
                    break;
                }
            }

            if (found == false) {
                return j;
            }
        }

        return -1;
    }
}
