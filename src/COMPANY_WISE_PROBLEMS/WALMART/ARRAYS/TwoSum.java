package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;
//Clarifying questions
//Can the input array be empty or null?
//Can the input array contain both +ve & -ve integers?
//Exactly one solution?

//Approach
//I will use a single-pass HashMap approach, where the key represents a previously encountered number and the value represents its index.
//For each element in the input array, I will calculate its complement by subtracting the current element from the target.
//If the complement exists in the HashMap, I will return its stored index and the current index. Otherwise, I will store the current element and
//its index in the HashMap. By checking for the complement before inserting the current element, I ensure that the same array element is never used twice.

//Time Complexity: O(N)
//Space Complexity: O(N)

import java.util.HashMap;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        if(nums==null || nums.length < 2)return new int[0];
        int complement = 0;
        HashMap<Integer,Integer> seen = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            complement = target - nums[i];
            if(seen.containsKey(complement)){
                return new int[]{seen.get(complement),i};
            }
            seen.put(nums[i],i);
        }
        return new int[0];
    }
}
