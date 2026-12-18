// Reverse Array using Two Pointers
// Topic: Arrays, Two Pointers
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public void reverse(int[] arr, int n) {
        int left = 0;
        int right = n - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}
