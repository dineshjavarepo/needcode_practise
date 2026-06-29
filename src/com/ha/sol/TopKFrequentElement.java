package com.ha.sol;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class TopKFrequentElement {
	
    public int[] topKFrequent(int[] nums, int k) {
        
    	int[] result = new int[k];
    	Map<Integer, Integer> map = new HashMap<>();
    	
    	for(int num : nums) {
    		map.put(num, map.getOrDefault(num, 0)+1);
    	}
    	
    	TreeSet<Integer> set = new TreeSet<Integer>();
    	for(int num1: map.keySet()) {
    		set.add(num1);
    	}
    	
    	if(set.size()>k) {
    		set.pollFirst();
    	}
    	
    	for(int i=0;i<k;i++) {
    		result[i]=set.pollFirst();
    	}
    	return result;
    }

}
