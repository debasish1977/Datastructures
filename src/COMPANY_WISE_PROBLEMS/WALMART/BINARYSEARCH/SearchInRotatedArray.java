package COMPANY_WISE_PROBLEMS.WALMART.BINARYSEARCH;

//Clarifying questions
//The input array can contain both +ve & -ve integers?
//The input array can be null or empty?
//All elements in the sorted rotated array nums are unique?
//Are all elements distinct or can duplicate exists?
//Can the input array be completely unrotated?
//Should I return -1 if target does not exist?
//Is O(LogN) time complexity required?

//Approach
//I will solve this using modified binary search
//The key observation is atleast one half of a rotated sorted array is sorted
//Initiate the left & right pointers
//Calculate the middle index
//If nums[mid] equals target, return mid
//I will determine if the left half is sorted by comparing nums[left] with nums[mid]
//If the left half is sorted:
//if target lies within sorted left half, move right to mid -1 else move left to mid + 1
//Otherwise the right half must be sorted
//If target lies within sorted right half, move left to mid + 1
//Otherwise move right to mid -1

//Time Complexity: O(LogN)
//Space Complexity: O(1)

public class SearchInRotatedArray {
    public int search(int[] nums, int target) {
        if(nums==null || nums.length==0) return -1;
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            int mid = left + (right-left)/2;
            if(nums[mid]==target){
                return mid;
            }
            //Check if the left array is sorted
            if(nums[left]<= nums[mid]){
                if(nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                }
                else{
                    left = mid + 1;
                }
            }
            else{
                //Check if right half is sorted
                if(nums[mid] < target && target <= nums[right]){
                    left = mid + 1;
                }
                else{
                    right = mid - 1;
                }

            }
        }
        return -1;
    }
}
