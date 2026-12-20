package COMPANY_WISE_PROBLEMS.WALMART.SLIDING_WINDOW;
//Clarifying questions
// Can the input string be null or empty?
// Does the string contain only uppercase
// English letters?
// Is k guaranteed to be non-negative?
// Can k be zero or greater than the string length?
// Can I replace any character with any other
// uppercase English letter?
// Do we need to perform at most k replacements
// or exactly k replacements?

// Approach
// The brute-force approach examines every possible
// substring and determines the minimum number of
// replacements required to make all characters equal.

// I can optimize this using a variable-size sliding
// window and a frequency array of size 26.

// For any window, the minimum number of replacements
// required is the window length minus the frequency
// of its most frequent character.

// Therefore, a window is valid when:
//
// windowLength - actualMaxFreq <= k

// I will maintain two pointers, left and right,
// representing the boundaries of the current window.

// I will expand the window using the right pointer
// and increment the frequency of the current character.

// I will maintain a historical maximum frequency
// encountered during window expansion.

// Whenever the window length minus the historical
// maximum frequency exceeds k, I will shrink the
// window from the left.

// While shrinking, I will decrement the frequency
// of the outgoing character and increment left.

// I will not decrease the historical maximum
// frequency because we only need the maximum
// achievable substring length, not every current
// window to be strictly valid.

// I will update the maximum length after adjusting
// the window.

// After processing the entire string,
// I will return the maximum length.

// Time Complexity: O(N)
// Space Complexity: O(1)


public class LongestRepeatingCharacterReplacement {
    public int characterReplacement(String s, int k) {
        if(s==null || s.isEmpty()){
            return 0;
        }
        int[] freq = new int[26];
        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;
        for(int right=0;right<s.length();right++){
            int index = s.charAt(right) - 'A';
            freq[index]++;
            maxFreq = Math.max(maxFreq,freq[index]);
            while(right -left + 1 - maxFreq > k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            maxLength = Math.max(maxLength,right-left+1);
        }
        return maxLength;
    }
}
