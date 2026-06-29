package com.ha.sol;

import java.util.HashSet;
import java.util.Set;

public class FindMissingFirstPositiveNum {
	
    public int firstMissingPositive(int[] nums) {
    	
    	Set<Integer> set = new HashSet<>();
    	for(int num:nums) {
    		if(num>0) {
    			set.add(num);
    		}
    	}
    	
    	int missing=1;
    	while(set.contains(missing))
		    missing++;
    	
    	
		return missing;
        
    }

}
