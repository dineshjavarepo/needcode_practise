package com.sw.sol;

import java.util.HashMap;
import java.util.Map;

public class LongestRepeatingCharacterReplacement {
	
    public int characterReplacement(String s, int k) {
    	
    	Map<Character, Integer> map = new HashMap<>();
    	int maxFreq=0;
    	int maxLen=0;
        int left=0;
        
        for(int right=0;right<s.length();right++) {
        	
        	char ch = s.charAt(right);
        	map.put(ch, map.getOrDefault(ch, 0)+1);
        	
        	maxFreq = Math.max(maxFreq, map.get(ch));
        	
        	while((right-left+1) - maxFreq > k) {
	        	char ch1 = s.charAt(left);
	        	map.put(ch1, map.get(ch1)-1);
	        	left++;
        	}
        	
        	maxLen = Math.max(maxLen, right-left+1);
        	
        }
      return maxLen;
        
    }

}
