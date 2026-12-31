package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;
//Clarifying questions
//Can the input array be null or empty?
//Can the array contain negative values, zero,and duplicate values?
//Can I assume exactly one valid solution exists?
//Can I return the indices in any order?
// Can I assume the same element cannot be used twice?
// What are the constraints on the input values
// and the array size?

//Approach
//The brute-force approach would examine every pair of elements, resulting in O(n²) time complexity.
//I can optimize this using a HashMap that stores previously visited values and their corresponding indices.
//For every element, I calculate the complement as target minus the current value. If the complement already exists in the HashMap, I have found
//the required pair and return both indices.
//Otherwise, I store the current value and index for subsequent iterations.
//By checking the complement before inserting the current element, I ensure that the same element is never used twice.

//Time Complexity: O(N)
//Space Complexity: O(N)

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        if(nums==null || nums.length < 2)return new int[0];
        Map<Integer,Integer> indexMap = new HashMap<>();
        int complement = 0;
        for(int i=0;i<nums.length;i++){
            complement = target - nums[i];
            if(indexMap.containsKey(complement)){
                return new int[]{indexMap.get(complement),i};
            }
            indexMap.put(nums[i],i);
        }
        return new int[0];
    }
}
