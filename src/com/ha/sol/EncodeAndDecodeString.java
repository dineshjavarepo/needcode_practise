package com.ha.sol;

import java.util.*;


public class EncodeAndDecodeString {
	
	
	 public String encode(List<String> strs) {
		 
		 StringBuilder sb = new StringBuilder();
		 
		 for(String str : strs) {
			 
			 sb.append(str.length());
			 sb.append("#");
			 sb.append(str);
			 
		 }

		 return sb.toString();
	 }

     public List<String> decode(String str) { 
    	 
    	 List<String> res = new ArrayList<>();
    	 int i=0;
    	 
    	 while(i < str.length()) {
    		 
    		 int j=i;
    		 
    		 while(str.charAt(j) != '#') {
    			 j++;
    		 }
    		 
    		 int length = Integer.parseInt(str.substring(i, j));
    		 
    		 String word = (String) str.substring(j+1, j+1+length);
    		 
    		 res.add(word);
    		 
    		 i = j+1+length;
    		 
    		 
    	 }
    	 
		return res;	 

     }

}
