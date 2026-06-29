package com.tp.sol;

public class RevserseString {
	
    public void reverseString(char[] s) {
        
    	int left =0;
    	int right = s.length;
    	
    	while(left<right) {
    		char c = s[left];
    		s[left] = s[right];
    		s[right] = c;
    		left++;
    		right--;
    	}
    }

}
