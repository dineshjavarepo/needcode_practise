package com.st.sol;

import java.util.Stack;

public class DialyTemprature {
	
    public int[] dailyTemperatures(int[] temperatures) {
    	
    	Stack<Integer> stack = new Stack<>();
    	int[] answer = new int[temperatures.length];
    	
    	for(int i=0;i<temperatures.length;i++) {
    		
    		while(!stack.isEmpty() && 
    				   temperatures[i] > temperatures[stack.peek()]) {
    			
    			int prevIndx = stack.pop();
    			answer[prevIndx] = i-prevIndx;
    				
    		}
    		stack.push(i);
    		
    	}
		return answer;
        
    }

}
