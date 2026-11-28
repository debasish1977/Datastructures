package NeetCode150.Arrays;

//Clarifying questions
//Can the input contain +ve, -ve & zero values?
//Can the input array be null or empty?
//Is the input array sorted or unsorted?
//Is exactly one valid solution guranteed?
//Can I use the same element twice?
//Can I retun the indices in any order?
//What are the constraints on the input values and target?

//Approach
//I will use a HashMap to store previously encountered numbers and their corresponding indices
//I will iterate through the input array once
//For each element I will calculate the complement as target - nums[i]
//If the complement exists in the HashMap, I will return its stored index and the current index
//Otherwise, I will insert the current number and its index into the HashMap
//Checking before the insertion ensures that I never use the same element twice

//Time Complexity: O(N)
//Space Complexity: O(N)


import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        if(nums==null || nums.length < 2)return new int[0];
        Map<Integer,Integer> freqMap = new HashMap<>();
        int complement = 0;
        for(int i=0;i<nums.length;i++){
            complement = target - nums[i];
            if(freqMap.containsKey(complement)){
                return new int[] {freqMap.get(complement),i};
            }
            freqMap.put(nums[i],i);
        }
        return new int[0];
    }
}
