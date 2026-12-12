package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;
//Clarifying questions
//Can the input array contain +ve integers,-ve integers and zero?
//Can the input array itself be null or empty?
//Can the input array be empty?
//Is exactly one solution guranteed?
//Can the same element be used twice?
//Can the array contain duplicate elements?
//What are the constraints on array size, integer values and target?

//Approach
//I will solve this problem using a HashMap that stores previously encountered values and their corresponding indices.
//For every element, I will calculate its complement by subtracting the current value from the target.
//If the complement exists in the HashMap, I will return its stored index along with the current index.
//Otherwise, I will insert the current value and its index into the HashMap.
//By checking for the complement before inserting the current element, I ensure that the same element is not used twice.

//Time Complexity: O(N)
//Space Complexity: O(N)

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        if(nums==null || nums.length==0)return new int[0];
        int complement = 0;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            complement = target - nums[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement),i};
            }
            map.put(nums[i],i);
        }
        return new int[0];
    }
}
