package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;
//Clarifying questions
//Can the input array be null or empty?
//Can the array contain negative integers or zero?
//What is the range of integer values?
//What is the maximum length of the input array?
//Can the input contain duplicate elements?
//Is the input array sorted?
//If multiple elements share the maximum frequency, should I return the sum of their frequencies?
//Can I modify the input array?

//Approach
/*
I can further optimize my solution by eliminating the second traversal of the HashMap.
I will maintain two variables, maxFreq and totalElements, while populating the frequency map.
Whenever I increment an element's frequency, I will compare its updated frequency against the current maximum frequency.
If the updated frequency exceeds the maximum frequency, I will update maxFreq and reset totalElements to the new frequency.
If the updated frequency equals the maximum frequency, I will add that frequency to totalElements.
Otherwise, both variables remain unchanged.
After processing all elements, I will return totalElements.
 */

//Time Complexity: O(N)
//Space Complexity: O(N)

import java.util.HashMap;
import java.util.Map;

public class CountElementsWithMaximumFrequency {
    public int maxFrequencyElements(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Map<Integer, Integer> freqMap = new HashMap<>();
        int maxFreq = 0;
        int totalElements = 0;

        for (int num : nums) {
            int freq = freqMap.getOrDefault(num, 0) + 1;
            freqMap.put(num, freq);

            if (freq > maxFreq) {
                maxFreq = freq;
                totalElements = freq;
            } else if (freq == maxFreq) {
                totalElements += freq;
            }
        }

        return totalElements;
    }
}
