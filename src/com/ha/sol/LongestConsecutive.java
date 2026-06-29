package com.ha.sol;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutive {
	
    public int longestConsecutive(int[] nums) {
    	
    	Set<Integer> set = new HashSet<>();
    	
    	for(int num:nums) {
    		set.add(num);
    	}
    	
    	int longest =0;
    	for(int num1 : set) {
    		
    		if(!set.contains(num1-1)) {
    			
    			int current = num1;
    			int len=1;
    			
    			while(set.contains(current+1)) {
    				len++;
    				current++;
    				
    			}
    				
    			
    			longest = Math.max(longest, len);
    		}
    	}
		return longest;
        
    }

}
