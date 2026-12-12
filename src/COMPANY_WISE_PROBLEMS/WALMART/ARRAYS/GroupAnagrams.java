package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;

//Clarifying questions
//Can the input array be null or empty?
//Do all strings contain only lowercase English letters?
//I can return the answer in any order?
//Can the input contain duplicate strings?
//Can I return the groups and their elements in any order?
//What is the maximum number of strings and maximum length of each string?

//Approach
//Since all strings contain only lowercase English letters, I will use a fixed-size frequency array of length 26
//to count the occurrences of each character.
//For every string, I will generate a canonical signature by serializing its character frequencies with delimiters.
//Two strings are anagrams if and only if their character frequency signatures are identical.
//I will use a HashMap where the key is the frequency signature and the value is a list of strings sharing that signature.
//If the signature does not exist, I will create a new list. Otherwise, I will append the current string to the existing list.
//Finally, I will return all the grouped lists from the HashMap.
//The expected time complexity is O(N × K), where N is the number of strings and K is the maximum string length.

//Time complexity: O(n*k)
//Space Complexity: O(n*k)

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        if(strs==null || strs.length==0)return result;
        Map<String,List<String>> freqMap = new HashMap<>();
        for(String str:strs){
            int[] freq = new int[26];
            for(int i=0;i<str.length();i++){
                char ch = str.charAt(i);
                freq[ch-'a']++;
            }
            StringBuilder strBuild = new StringBuilder();
            for(int i=0;i<freq.length;i++){
                strBuild.append('#');
                strBuild.append(freq[i]);
            }
            String key = strBuild.toString();
            if(!freqMap.containsKey(key)){
                freqMap.put(key,new ArrayList<>());
            }
            freqMap.get(key).add(str);
        }
        return new ArrayList<>(freqMap.values());
    }
}
