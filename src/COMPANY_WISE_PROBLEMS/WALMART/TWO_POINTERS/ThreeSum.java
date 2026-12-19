package COMPANY_WISE_PROBLEMS.WALMART.TWO_POINTERS;
//Clarifying questions
//Can the array contain positive and negative integers?
//Can the input array be empty?
//Can the input array contain null or zero?
//Do I need to return unique triplets of values or indices?
//Can I modify the input array by sorting it?
//Does the ordering of the result matter?

//Approach
//I will solve this using Two Pointers
//I will first sort the input array.
//Then I will iterate through the array, fixing one element at index i and skipping duplicate fixed elements.
//If the sum is negative, I move the left pointer forward to increase the sum. If the sum is positive,
//I move the right pointer backward to decrease the sum.
//Else I will move the pointers

//Time Complexity: O(N2)
//Space Complexity: O(1)

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if(nums==null || nums.length < 3) return result;
        //Sort the array
        Arrays.sort(nums);
        for(int i=0;i<nums.length - 2;i++){
            if(i > 0 && nums[i]==nums[i-1])continue;
            int left = i+1;
            int right = nums.length - 1;
            while(left < right){
                int sum = nums[i]+nums[left]+nums[right];
                if(sum ==0){
                    result.add(Arrays.asList(nums[i],nums[left],nums[right]));
                    left++;
                    right--;
                    while(left < right && nums[left] == nums[left-1])left++;
                    while(left < right && nums[right] == nums[right+1])right--;
                }
                else if(sum < 0){
                    left++;
                }
                else{
                    right--;
                }
            }

        }
        return result;
    }
}
