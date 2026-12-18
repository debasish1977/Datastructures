package COMPANY_WISE_PROBLEMS.WALMART.TWO_POINTERS;
//Clarifying Questions
//Can the input array contain negative numbers, positive numbers and zero?
//Do I need to return unique triplets of values or indices?
//Does the ordering of triplets matter?
//Can I modify the input array by sorting it?
//Can the array be null or contain fewer than three elements?

//Approach
//The brute-force approach would be to examine every possible triplet using three nested loops, which takes O(n³) time.
//I can optimize this by sorting the input array and reducing the problem to a series of Two Sum problems.
//I will iterate through the sorted array, fixing one element at a time. For each fixed element, I will initialize the left pointer at i + 1 and
//the right pointer at the last element.
//If the sum of the three elements is less than zero, I will increment the left pointer to increase the sum. If the sum is greater than zero, I
//will decrement the right pointer to decrease the sum.
//If the sum equals zero, I will record the triplet, move both pointers and skip duplicate values.
//I will also skip duplicate fixed elements to ensure that the result contains only unique triplets. Since the array is sorted, I can terminate
//early when the fixed element becomes positive.

//Time Complexity: O(N2)
//Space Complexity: O(N)

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if(nums==null || nums.length < 3)return result;
        Arrays.sort(nums);
        for(int i=0;i<nums.length - 2;i++){
            //No valid triplet can start with a positive number
            if(nums[i] > 0){
                break;
            }

            //Skip duplicate fixed element
            if(i > 0 && nums[i]==nums[i-1]){
                continue;
            }
            int left = i + 1;
            int right = nums.length - 1;
            while(left < right){
                int sum = nums[i] + nums[left] + nums[right];
                if(sum ==0){
                    result.add(Arrays.asList(nums[i],nums[left],nums[right]));
                    left++;
                    right--;
                    //Skip duplicate left values
                    while(left < right && nums[left]==nums[left-1]){
                        left++;
                    }
                    //Skip duplicate right values
                    while(left < right && nums[right]==nums[right+1]){
                        right--;
                    }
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
