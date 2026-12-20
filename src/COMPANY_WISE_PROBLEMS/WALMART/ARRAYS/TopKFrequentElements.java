package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;

//Clarifying questions
//Can the input array contain both +ve and -ve integers?
//Can the input array be null or empty?
//Is the answer guaranteed to be unique?
//Can I return the result in any order?
//Is k guaranteed to be between 1 and the number of distinct elements?


//Approach
//I will solve this using HashMap & bucket approach
//I will first iterate through the input array and populate the HashMap with the element and corresponding frequency
//Then I will iterate through the frequency map and populate the bucket
//Then I will iterate through the input array and will populate the input array

//Time Complexity: O(N)
//Space Complexity: O(N)

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        if(nums==null || nums.length==0)return new int[0];
        HashMap<Integer,Integer> freqMap = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            freqMap.put(nums[i],freqMap.getOrDefault(nums[i],0)+1);
        }
        List<Integer>[] buckets = new List[nums.length+1];
        for(int i=0;i<buckets.length;i++){
            buckets[i]=new ArrayList<>();
        }
        for(Map.Entry<Integer,Integer> entry:freqMap.entrySet()){
            int key = entry.getKey();
            int value = entry.getValue();
            buckets[value].add(key);
        }

        // Step 4: Collect top K frequent elements
        int[] result = new int[k];
        int idx=0;
        for(int i=buckets.length - 1;i > 0 && idx < k;i--){
            for(int val:buckets[i]){
                result[idx++]=val;
                if(idx==k){
                    break;
                }
            }
        }
        return result;
    }
}
