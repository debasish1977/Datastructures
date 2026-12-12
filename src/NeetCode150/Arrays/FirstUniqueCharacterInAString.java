package NeetCode150.Arrays;

//Clarifying questions
//Can the input string be null or empty?
//The string will contain only lowercase letters?
//Should I return the original string index of the first non-repeating character?
//Should I return -1 if no unique character exists?
//What is the maximum length of the input string?

//Approach
//Since the input contains only lowercase English letters, I will use a fixed-size frequency array of length 26.
//During the first pass, I will count the frequency of each character.
//During the second pass, I will traverse the original string in its original order and return the index of the first character whose frequency
//is one.
//If no such character exists, I will return -1.


//Time complexity: O(N)
//Space Complexity: O(1)

public class FirstUniqueCharacterInAString {
    public int firstUniqChar(String s) {
        if(s==null || s.length()==0) return -1;
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }
        for(int i=0;i<s.length();i++){
            if(freq[s.charAt(i)-'a']==1){
                return i;
            }
        }
        return -1;
    }
}
