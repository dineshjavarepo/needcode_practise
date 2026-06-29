package com.ha.sol;
import java.util.*;

public class MajorityElementII {

    public List<Integer> majorityElement(int[] nums) {
    	
    	List<Integer> result = new ArrayList<>();
    	Map<Integer, Integer> map = new HashMap<>();
    	
    	int max = nums.length/3;
    	
    	for(int num : nums) {
    		map.put(num, map.getOrDefault(num, 0)+1);
    	}
    	
    	for(Map.Entry<Integer, Integer> ent : map.entrySet()) {
    		if(ent.getValue() > max) {
    			result.add(ent.getKey());
    		}
    	}
		return result;
        
    }
}
