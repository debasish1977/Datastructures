package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;

//Clarifying questions
// Does each string contain only lowercase English letters?
// Can the array contain empty strings?
// Can the array contain duplicate strings?
// Can I return the groups and their elements in any order?
// What are the maximum number and length of strings?
// Can individual strings be null?

// Approach:
// Anagrams contain identical character frequencies.
//
// 1. Initialize a HashMap that maps a frequency
//    signature to a list of strings.
//
// 2. Iterate through each string in the input array.
//
// 3. Create a frequency array of size 26 and count
//    the occurrences of each character.
//
// 4. Generate a unique key from the frequency array
//    using a delimiter to avoid ambiguous signatures.
//
// 5. If the key does not exist in the HashMap,
//    initialize an empty list for that key.
//
// 6. Add the current string to its corresponding group.
//
// 7. Return all the grouped lists from the HashMap.

//Time complexity: O(n*k)
//Space Complexity: O(n*k)

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs==null)return new ArrayList<>();
        Map<String,List<String>> freqMap = new HashMap<>();
        for(String str:strs){
            int[] freq = new int[26];
            for(int i=0;i<str.length();i++){
                char ch = str.charAt(i);
                freq[ch-'a']++;
            }
            StringBuilder strBuild = new StringBuilder();
            for(int count:freq){
                strBuild.append('#').append(count);
            }
            String key = strBuild.toString();
            freqMap.computeIfAbsent(key,k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(freqMap.values());
    }
}
