package NeetCode150.Arrays;

//Clarifying questions
//Can the input contain negative numbers, positive numbers and zero?
//Can the input contain duplicate values?
//Are we guranteed exactly one valid solution?
//Can I assume the input contains atleast two elements?
//We cant reuse the same index?
//Can the indices be returned in any order?
//What are the constraints on the input values and target?

//Approach
//A brute force approach would examine every pair of elements resulting in O(N2) time complexity
//As I iterate through the input array, I calculate the complement by subtracting the current element from the target.
//If the complement already exists in the HashMap, I return its stored index along with the current index. Otherwise,
//I insert the current value and its index into the HashMap.
//By checking for the complement before inserting the current element, I ensure that the same index is never reused.
//This gives us expected O(N) time complexity and O(N) auxiliary space.

//Time Complexity: O(N)
//Space Complexity: O(N)


import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        if(nums==null || nums.length==0)return new int[0];
        HashMap<Integer,Integer> map = new HashMap<>();
        int complement = 0;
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
