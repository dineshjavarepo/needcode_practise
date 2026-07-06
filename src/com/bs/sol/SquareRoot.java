package com.bs.sol;


public class SquareRoot {

    public int mySqrt(int x) {
    	
    	int left =0;
    	int right=x;
    	int ans=0;
    	
    	while(left<=right) {
    		int mid = (left+right)/2;
    		
    		long sqr = (long)mid*mid;
    		if(sqr==x){
    			return mid;
    		}
    		if(sqr < x) {
    			ans=mid;
    			left = mid+1;
    			
    		}else {
    			right = mid-1;
    		}
    	}
    	
    	
    	
    	return ans;
        
    }
}
