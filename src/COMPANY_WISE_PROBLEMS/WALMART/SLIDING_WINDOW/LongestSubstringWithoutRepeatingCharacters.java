package COMPANY_WISE_PROBLEMS.WALMART.SLIDING_WINDOW;

//Clarifying questions
//Can the input string be null or empty?
//Can the string contain uppercase and lowercase letters, digits, spaces and special characters?
//Is character comparison case-sensitive?
//Should I return the length of the longest substring or the actual substring?

//Approach
// I will solve this problem using a variable-size sliding window and a HashMap.
// The HashMap will store each character and its most recent occurrence index.
// I will maintain two pointers, left and right, representing the current window.
// I will iterate through the string using right.
// If the current character has been seen before,I will move the left pointer to the maximum of:
// 1. The current left pointer.
// 2. The previous occurrence index + 1.
// This ensures that the window remains valid
// and that the left pointer never moves backward.
// I will calculate the current window length
// using right - left + 1.
// I will update the maximum window length.
// Finally, I will return the maximum length.

// Time Complexity: O(N) expected
// Space Complexity: O(min(N, character set size))

import java.util.HashMap;

public class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {
        if(s==null || s.length()==0)return 0;
        HashMap<Character,Integer> lastSeen = new HashMap<>();
        int left = 0;
        int maxLength = 0;
        for(int right=0;right<s.length();right++){
            char current = s.charAt(right);
            if(lastSeen.containsKey(current)){
                left = Math.max(left,lastSeen.get(current)+1);
            }
            lastSeen.put(current,right);
            maxLength = Math.max(maxLength,right-left+1);
        }
        return maxLength;
    }
}
