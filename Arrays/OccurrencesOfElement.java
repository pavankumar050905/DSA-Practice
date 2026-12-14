// LeetCode 3159 - Find Occurrences of an Element in an Array
// Topic: Arrays
// Time Complexity: O(n + m), where n = nums.length and m = queries.length
// Space Complexity: O(n)

import java.util.ArrayList;

class Solution {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        ArrayList<Integer> indices = new ArrayList<>();
        int[] answer = new int[queries.length];

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == x) {
                indices.add(i);
            }
        }

        for (int i = 0; i < queries.length; i++) {
            int k = queries[i];

            if (k <= indices.size()) {
                answer[i] = indices.get(k - 1);
            } else {
                answer[i] = -1;
            }
        }

        return answer;
    }
}
