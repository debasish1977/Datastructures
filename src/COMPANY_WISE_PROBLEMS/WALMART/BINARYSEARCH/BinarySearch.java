package COMPANY_WISE_PROBLEMS.WALMART.BINARYSEARCH;
//Explain
//Array sorted in ascending integers?
//Can array be empty?

//Plan
//Its a binary search problem

//Time Complexity: O(logN)
//Space Complexity: O(1)

public class BinarySearch {
    public int search(int[] nums, int target) {
        if(nums==null || nums.length==0)return 0;
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            int mid = left + (right-left)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]<target){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        return -1;
    }
}
