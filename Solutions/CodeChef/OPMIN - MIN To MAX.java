// Problem: OPMIN - MIN To MAX
// Link: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/OPMIN

import java.util.*;
class Solution {
    public int countNonMinimum(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        int min=Integer.MAX_VALUE;
        int count=0;
        for(int num:nums){
            if(num<min){
                min=num;
            }
        }
        for(int num:nums){
            if(min==num){
                count++;
            }
        }
        return nums.length-count;
        
    }
}

