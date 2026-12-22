package COMPANY_WISE_PROBLEMS.WALMART.BINARYSEARCH;

//Clarifying questions
// Was the original array sorted in ascending order?
// Are all elements in the array distinct,or can the array contain duplicates?
// Can the array be unrotated?
// Can the input array be null or empty?
// Can the array contain both positive and negative integers?
// Should I return -1 if the target is not found?


// Approach:
// I will solve this problem using modified binary search.

// The key observation is that in a rotated sorted array
// with distinct elements, at least one half of the
// current search space is always sorted.

// 1. I will initialize two pointers, left and right,
//    representing the boundaries of the search space.

// 2. While left <= right, I will calculate the middle
//    index using an overflow-safe expression.

// 3. If the middle element equals the target,
//    I will return the middle index.

// 4. Otherwise, I will determine which half is sorted
//    by comparing nums[left] with nums[mid].

// 5. If the left half is sorted:
//    a. If the target lies within the sorted left half,
//       I will move right to mid - 1.
//    b. Otherwise, I will move left to mid + 1.

// 6. If the right half is sorted:
//    a. If the target lies within the sorted right half,
//       I will move left to mid + 1.
//    b. Otherwise, I will move right to mid - 1.

// 7. I will repeat this process until the target is found
//    or the search space is exhausted.

// 8. If the target is not found, I will return -1.

// Time Complexity: O(log N)
// Space Complexity: O(1)

public class SearchInRotatedArray {
    public int search(int[] nums, int target) {
        if(nums==null || nums.length==0)return -1;
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            int mid = left + (right - left)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[left]<= nums[mid]){
                if(nums[left]<=target && target <= nums[mid]){
                    right = mid - 1;
                }
                else{
                    left = mid + 1;
                }
            }
            else{
                //The right half must be sorted
                if(nums[mid]<target && target <= nums[right]){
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
