package com.ha.sol;

import java.util.Arrays;

public class TwoSum {

   public int[] twoSum(int[] nums, int target) {
        
	   int[] result = new int[2];
	   
	   for(int j=0;j<nums.length-1;j++) {
		   for(int i=1;i<nums.length;i++) {
			   if(j!=i && nums[j]+nums[i]==target) {
				   result[0] = j;
				   result[1] = i;
				   break;
				   
			   }
		   } 
	   }
	   
	  Arrays.sort(result);
	  return result;
    }
}
