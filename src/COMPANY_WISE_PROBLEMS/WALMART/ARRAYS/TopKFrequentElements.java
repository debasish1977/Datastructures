package COMPANY_WISE_PROBLEMS.WALMART.ARRAYS;

//Clarifying Questions
// 1. Can the input array be null or empty?
// 2. Can the array contain negative integers and zero?
// 3. Is k guaranteed to be between 1 and the number of distinct elements?
// 4. Can the result be returned in any order?
// 5. Is the answer guaranteed to be unique?
// 6. Do we need better than O(N log N) time?

//Approach
//I will first build a frequency map. Since the maximum possible frequency of any element is N, I can create N+1 buckets, where each bucket index
//represents a frequency. I will then traverse the buckets in descending order and collect exactly K elements. This avoids sorting and gives us
//expected O(N) time complexity and O(N) auxiliary space.

//Time Complxity: O(N)
//Space Complexity: O(N)

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        if(nums==null || nums.length==0 || k <=0) return new int[0];
        HashMap<Integer,Integer> freqMap = new HashMap<>();
        for(int num:nums){
            freqMap.put(num,freqMap.getOrDefault(num,0)+1);
        }
        List<Integer>[] buckets = new List[nums.length+1];
        for(int i=0;i<=nums.length;i++){
            buckets[i] = new ArrayList<>();
        }
        for(Map.Entry<Integer,Integer> entry:freqMap.entrySet()){
            int key = entry.getKey();
            int value = entry.getValue();
            buckets[value].add(key);
        }

        int[] result = new int[k];
        int idx = 0;
        for(int i=buckets.length - 1;i > 0 && idx < k;i--){
            for(int key:buckets[i]){
                result[idx++] = key;
                if(idx==k)
                    break;
            }
        }
        return result;
    }
}
