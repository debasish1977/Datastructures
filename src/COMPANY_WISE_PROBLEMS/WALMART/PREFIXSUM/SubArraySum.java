package COMPANY_WISE_PROBLEMS.WALMART.PREFIXSUM;

//Clarifying questions
// Can the input array contain positive integers,
// negative integers and zeros?
// Can the input array be null or empty?
// Can k be negative or zero?
// Should overlapping contiguous subarrays
// be counted separately?

//Approach
//The brute-force approach examines all possible contiguous subarrays using a running sum, resulting in O(n²) time complexity.
//I can optimize this using prefix sums and a HashMap that stores the frequency of previously encountered prefix sums.
//I will initialize the HashMap with prefix sum zero and frequency one to account for subarrays starting at index zero.
//For each element, I calculate the current prefix sum and check whether prefixSum minus k exists in the HashMap.
//If it exists, I increment the total count by its frequency.
//Regardless of whether a match exists, I update the frequency of the current prefix sum.
//After processing the entire array, I return the total count.
//The expected time complexity is O(n), and the auxiliary space complexity is O(n).

//Time Complexity: O(N)
//Space Complexity: O(N)

import java.util.HashMap;

public class SubArraySum {
    public int subarraySum(int[] nums, int k) {
        if(nums==null || nums.length==0)return 0;
        int count = 0;
        int prefixSum = 0;
        HashMap<Integer,Integer> freqMap = new HashMap<Integer,Integer>();
        freqMap.put(0,1);
        for(int num:nums){
            prefixSum += num;
            count += freqMap.getOrDefault((prefixSum-k),0);
            freqMap.put(prefixSum,freqMap.getOrDefault(prefixSum,0)+1);
        }
        return count;
    }
}
