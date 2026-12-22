// Reverse String using Two Pointers
// Topic: List, Two Pointers
// Time Complexity: O(n)
// Space Complexity: O(1)

import java.util.List;

class Solution {
    public void reverseString(List<Character> s) {
        int left = 0;
        int right = s.size() - 1;

        while (left < right) {
            char temp = s.get(left);
            s.set(left, s.get(right));
            s.set(right, temp);
            left++;
            right--;
        }
    }
}