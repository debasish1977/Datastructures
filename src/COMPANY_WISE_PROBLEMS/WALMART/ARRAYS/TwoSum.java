package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;
//Clarifying Questions
//Can the input array be null or empty?
//Can the array contain negative numbers or zero?
//Can the array contain duplicate numbers?
//Is exactly one valid solution guranteed?
//If no solution exists, what should I return?

//Approach
//I will solve this using HashMap & by calculating complement
//First I will iterate through the input arrays and will calculate the complement for every element
//Then I will check if the complement exists in the HashMap
//If the complement exists in the HashMap, then I will return the indices
//Else I will return the empty input array

//Time Complexity:O(N)
//Space Complexity: O(N)

import java.util.HashMap;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        if(nums==null || nums.length==0){
            return new int[0];
        }
        int complement = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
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
