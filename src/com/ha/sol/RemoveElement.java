package com.ha.sol;


public class RemoveElement {

   public static int removeElement(int[] nums, int val) {  
	  
	   int count =0;   
	   for(int num: nums) {
		   if(num != val)
			   nums[count++] = num;		   
	   }
	  
	   return count;
        
    }
}
