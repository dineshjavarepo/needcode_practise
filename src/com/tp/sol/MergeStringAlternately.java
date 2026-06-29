package com.tp.sol;

public class MergeStringAlternately {
	
	 public String mergeAlternately(String word1, String word2) {
		 
		 StringBuffer bf = new StringBuffer();
		 
		 int i=0;
		 int j=0;
		 
		 while(i<word1.length() && j< word2.length()) {
			 bf.append(word1.charAt(i));
			 bf.append(word2.charAt(j));
			 
			 i++;
			 j++;
		 }
		 
		 while(i<word1.length()) {
			 bf.append(word1.charAt(i++));
		 }
	     
		 while(j<word2.length()) {
			 bf.append(word2.charAt(j++));
		 }
		 
		 return bf.toString();
		 
	 }

}
