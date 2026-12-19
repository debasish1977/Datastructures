package COMPANY_WISE_PROBLEMS.WALMART.PREFIXSUM;

//Clarifying questions
//The input array contains both +ve & -ve integers?
//The input array can be empty?
//Can k be negative or zero?
//Do we need to count all contiguous subarrays, including overlapping ones?
//What are the input size and integer value constraints?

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

import java.util.HashMap;

public class SubArraySum {
    public int subarraySum(int[] nums, int k) {
        if(nums==null || nums.length==0)return 0;
        HashMap<Integer,Integer> prefixMap = new HashMap<>();
        prefixMap.put(0,1);
        int prefixSum = 0;
        int maxCount = 0;
        for(int i=0;i<nums.length;i++){
            prefixSum += nums[i];
            if(prefixMap.containsKey(prefixSum -k)){
                maxCount += prefixMap.get(prefixSum -k);
            }
            prefixMap.put(prefixSum,prefixMap.getOrDefault(prefixSum,0)+1);
        }
        return maxCount;
    }
}
