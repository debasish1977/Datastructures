package NeetCode150.Arrays;

//Clarifying questions
//Are both strings restricted to lowercase english letters[a-z]?
//Can either string be null or empty?
//Can the two strings have different lengths?
//Should the characters be case sensitive?

//Approach
//Since both the strings contains only lowercase letters
//I will create a frequency array and will add the characters there.
//If the length of the frequency array is greater then zero then its not an anagram
//Else its an anagram

//Time Complexity: O(N)
//Space Complexity: O(1)

public class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if(s==null || t==null){
            return s==t;
        }
        if(s==null && t==null){
            return true;
        }

        if(s.length() != t.length()){
            return false;
        }
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
            freq[t.charAt(i)-'a']--;
        }
        for(int count:freq){
            if(count!=0){
                return false;
            }
        }
        return true;
    }
}
