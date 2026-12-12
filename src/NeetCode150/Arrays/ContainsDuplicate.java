package NeetCode150.Arrays;

//Clarifying Questions
//Can the input contain positive integers, negative integers and zero?
//Can the input array be null or empty?
//Should I return true if any element appears at least twice, and false otherwise?
//What is the maximum input array size?
//Are the integer values bounded within a specific range?
//Can I modify the original input array?

//Approach
//I will use a HashSet to maintain all previously encountered elements. I will iterate through the input array once. For every element, I //will check whether it already exists in the HashSet. If it does, I will immediately return true. Otherwise, I will insert it into the //HashSet and continue.
//If I finish traversing the entire array without finding a duplicate, I will return false. This approach takes expected O(N) time and O(N) //auxiliary space, without modifying the original input.

//Time Complexity: O(N)
//Space Complexity: O(N)

import java.util.HashSet;
import java.util.Set;
public class ContainsDuplicate {
    public boolean hasDuplicate(int[] nums) {
        if(nums==null || nums.length < 2)
        {
            return false;
        }
        Set<Integer> seen = new HashSet<>();
        for(int num:nums){
            if(!seen.add(num)){
                return true;
            }
        }
        return false;
    }
}
