package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;

//Clarifying Questions
//Can the input array be null or empty?
//Can individual strings be null or empty?
//Can I assume all characters are lowercase english letters?
//I can return the answer in any order?
// 4. Can I return the groups and their elements in any order?
// 5. Can the input contain duplicate strings?

//Approach
//I will use a HashMap where the key represents the character-frequency signature of a string, and the value represents
//a list of strings sharing that signature.
//For every string in the input array, I will create a frequency array of size 26 and count the occurrences of each character.
//I will then serialize the frequency array into a uniquely identifiable key using delimiters to prevent ambiguous signatures.
//If the key already exists in the HashMap, I will append the current string to its corresponding group. Otherwise, I will create a new group.
//Finally, I will return all the values of the HashMap.
//Since two strings are anagrams if and only if their character frequencies are identical, this approach correctly groups all anagrams.

//Time Complexity: O(n*k)
//Space Complexity: O(n*k)

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs==null || strs.length ==0){
            return new ArrayList<>();
        }

        Map<String,List<String>> groups = new HashMap<>();
        for(String str:strs){
            int[] freq = new int[26];
            for(int i=0;i<str.length();i++){
                char ch = str.charAt(i);
                freq[ch - 'a']++;
            }
            StringBuilder signature = new StringBuilder();
            for(int count:freq) {
                signature.append('#');
                signature.append(count);
            }
            String key = signature.toString();
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(groups.values());
    }
}
