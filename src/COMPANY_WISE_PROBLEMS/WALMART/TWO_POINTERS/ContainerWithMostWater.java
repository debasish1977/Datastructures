package COMPANY_WISE_PROBLEMS.WALMART.TWO_POINTERS;

//Clarifying questions
//Can the input array be null or empty?
//Can the array contain negative values?
//Can the array contain zero?
//What is the minimum array length?
//What is the maximum array length?
//What is the range of heights?
//Should I return the maximum area or indices?
//Can the container be slanted?
//Can the calculated area exceed Integer.MAX_VALUE?

//Approach
/*
I will use a two-pointer approach, initializing the left pointer at the beginning of the array and the right pointer at the end.
At each iteration, I will calculate the width as the difference between the two pointers. The effective height will be the minimum of the two heights because the shorter boundary determines how much water the container can hold.
I will calculate the area and update the global maximum.
Since moving either pointer reduces the width, the only possibility of finding a larger area is by potentially increasing the limiting height. Therefore, I will move the pointer corresponding to the shorter boundary.
I will continue until both pointers meet and return the maximum area.
*/

//Time Complexity: O(N)
//Space Complexity: O(1)

public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        if(height==null || height.length < 2)return 0;
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;
        while(left < right){
            int width = right - left;
            int ht = Math.min(height[right],height[left]);
            int area = width * ht;
            maxArea = Math.max(area,maxArea);
            if(height[left] < height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxArea;
    }
}
