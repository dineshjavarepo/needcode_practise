package com.sw.sol;

public class PermutationInString {
	
    public boolean checkInclusion(String s1, String s2) {
    	
        int[] s1Count= new int[26];
        int[] slidingWindow = new int[26];
        boolean match= false;
        
        for(char ch : s1.toCharArray()) {
        	s1Count[ch - 'a']++;
        }
        
        int left=0;
        
        for(int right=0;right<s2.length();right++) {
        	
        	slidingWindow[s2.charAt(right)-'a']++;
        	
        	if(right-left+1 > s1.length()) {
        		slidingWindow[s2.charAt(left)-'a']--;
        		left++;
        	}
        	
        	
        	if(right-left+1 == s1.length()) {
        		match = true;
        		for(int i=0;i<26;i++) {
        			if(s1Count[i]!=slidingWindow[i]) {
        				match = false;
        			}
        		}
        		
        		if(match)
        			 return true;
        		
        	}
        	
        }
		return match;   
        
    }

}
