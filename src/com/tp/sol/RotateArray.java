package com.tp.sol;

public class RotateArray {

	 public void rotate(int[] nums, int k) {
		 
		 k = k%nums.length;
		 
		 rotatearray(nums, k , nums.length);
		 rotatearray(nums, 0 , k);
		 rotatearray(nums, 0 , nums.length);
		 
	        
	 }
	 
	 public void rotatearray(int[] arry, int i , int j) {
		 
		 while(i<j) {
			 int temp = arry[j];
			 arry[j] = arry[i];
			 arry[i] = temp; 
			 i++;
			 j--;
		 }
	 }
}
