// Most Frequent Element
// Topic: Arrays, HashMap, Frequency Counting
// Time Complexity: O(n) expected
// Space Complexity: O(n)

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int mostFrequentElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFrequency = 0;
        int answer = -1;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int element = entry.getKey();
            int frequency = entry.getValue();

            if (frequency > maxFrequency ||
                (frequency == maxFrequency && element < answer)) {
                maxFrequency = frequency;
                answer = element;
            }
        }

        return answer;
    }
}
