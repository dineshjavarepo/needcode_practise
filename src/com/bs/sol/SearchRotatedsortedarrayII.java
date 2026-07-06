package com.bs.sol;

public class SearchRotatedsortedarrayII {
	
   public boolean search(int[] nums, int target) {
	   
	  int left =0;
	  int right = nums.length-1;
	  
	  while (left<=right) {
		int mid = (left+right)/2;
		
		if(nums[mid] == target)
			return true;
		
		if(nums[left]==nums[mid]) {
			left++;
		}
		//left side sorted
		else if(nums[left] <= nums[mid]) {
			if(target >= nums[left] && target < nums[mid]) {
				right = mid-1;
			}else{
				left = mid+1;
			}
					
		}else {//right side sorted
			if(target < nums[right] && target > nums[mid]) {
				left = mid+1;
			}else {
				right = mid-1;
			}
			
		}	
		
	   }
	   
	   return false;
        
    }

}
