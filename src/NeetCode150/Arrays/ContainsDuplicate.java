package NeetCode150.Arrays;

//Clarifying Questions
//Can the input contain positive, negative & zero values?
//Can the input array be null or empty?
//Should I return true as soon as I find any duplicate?
//What is the maximum size of input array?
//Can I use additional memory?
//Can I modify the original input array?

//Approach
//I will solve this using a HashSet to keep track of previously encountered elements?
//I will iterate through the input array
//For each element I will check whether it already exixts in the HashSet
//If it exists then I found duplicate and will return true
//If I complete the traversal without finding a duplicate then I return false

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
