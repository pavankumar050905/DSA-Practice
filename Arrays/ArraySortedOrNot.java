// Check if Array Is Sorted
// Topic: Arrays
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    boolean arraySortedOrNot(int[] arr, int n) {
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }

        return true;
    }
}
