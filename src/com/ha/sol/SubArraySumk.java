package com.ha.sol;

public class SubArraySumk {
	
    public int subarraySum(int[] nums, int k) {
    	
    	int maxLen =0;
    	int sum=0;
    	
    	for(int i=0;i<nums.length;i++) {
    		
    		sum +=nums[i];
    		
    		maxLen = i+1;
    		
    		if(sum==k) {
    			maxLen = Math.max(maxLen, i+1);
    		}
    		
    		
    	}
		return maxLen;
        
    }

}
