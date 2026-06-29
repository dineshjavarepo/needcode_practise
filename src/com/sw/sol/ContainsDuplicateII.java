package com.sw.sol;

import java.util.HashMap;
import java.util.Map;

public class ContainsDuplicateII {
	
    public boolean containsNearbyDuplicate(int[] nums, int k) {
    	
    	Map<Integer, Integer> map = new HashMap<>();
    	
    	for(int i=0;i<nums.length;i++) {
    		
    		if(map.containsKey(nums[i])){
    			int prevIndex = map.get(nums[i]);
    			int val = i - prevIndex;
    			if(val<=k) {
    				return true;
    			}
    		}
    		
    		map.put(nums[i], i);
    	}
		return false;
        
    }

}
