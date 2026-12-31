package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;
//Clarifying questions
//Can the input array be null or empty?
//Can I assume exactly one valid solution exists?
//Can the array contain positive, negative and zero values?
//Can the array contain duplicate values?
//Should I return the indices rather than the values?
//Can I assume that the same element cannot be used twice?
//Does the order of the returned indices matter?
//What are the constraints on array size and integer values?

// Approach
// 1. I will use a one-pass HashMap approach to avoid
//    the O(N^2) brute-force solution.
//
// 2. The HashMap will store previously visited elements
//    as keys and their corresponding indices as values.
//
// 3. Iterate through the input array.
//
// 4. For every element, calculate:
//    complement = target - nums[i].
//
// 5. Check whether the complement already exists
//    in the HashMap.
//
// 6. If it exists, return the index of the complement
//    and the current index.
//
// 7. Otherwise, insert the current element and its
//    corresponding index into the HashMap.
//
// 8. If no solution is found, return an empty array.
//
// Checking before insertion ensures that we never
// use the same element twice.

//Time Complexity: O(N)
//Space Complexity: O(N)

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        if(nums==null || nums.length < 2)return new int[0];
        Map<Integer,Integer> indexMap = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int complement = target - nums[i];
            if(indexMap.containsKey(complement)){
                return new int[]{indexMap.get(complement),i};
            }
            indexMap.put(nums[i],i);
        }
        return new int[0];
    }
}
