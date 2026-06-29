package com.ha.sol;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
	
    public int majorityElement(int[] nums) {
        
    	Map<Integer, Integer> map = new HashMap<>();
    	
    	for(int num : nums) {
    		map.put(num, map.getOrDefault(num, 0)+1);
    	}
    	
    	int maj = nums.length/2;
    	
    	for(Map.Entry<Integer, Integer> ent : map.entrySet()) {
    		if(ent.getValue()>maj) {
    			return ent.getKey();
    		}
    	}
		return 0;
    	
    }

}
