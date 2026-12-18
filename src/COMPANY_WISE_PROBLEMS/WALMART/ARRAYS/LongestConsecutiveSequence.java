package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;

//Clarifying questions
//Will the input array be empty or null?
//Can the input array contain positive,negative or zero value?
//Can the array contain duplicate values?
//Can I assume the input array is unsorted?
//Do I need to return the sequene or only its length?
//What are the constraints on the integer values?

//Approach
//One approach is to sort the input array and then identify consecutive elements while ignoring duplicates. This would take O(N log N) time.
//To optimize this to expected linear time, I will use a HashSet to store all unique input elements.
//I will iterate through the HashSet and determine whether each number is the beginning of a consecutive sequence by checking whether its predecessor exists.
//If its predecessor does not exist, I will repeatedly check for consecutive successors and calculate the sequence length.
//I will maintain the maximum sequence length encountered.
//Since I only expand sequences from their starting points, every unique element participates in at most one sequence expansion. Therefore, the
//overall expected time complexity is O(N), with O(N) auxiliary space.

//Time Complexity: O(N)
//Space Complexity: O(N)

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public int longestConsecutive(int[] nums) {
        if(nums==null || nums.length==0)return 0;
        Set<Integer> freqSet = new HashSet<>();
        int maxLength = 0;
        int length = 0;
        for(int num:nums){
            freqSet.add(num);
        }
        for(int num:freqSet){
            if(!freqSet.contains(num-1)){
                length = 1;
                int key = num;
                while(freqSet.contains(key+1)){
                    length++;
                    key++;
                }
            }
            maxLength = Math.max(length,maxLength);
        }
        return maxLength;
    }
}
