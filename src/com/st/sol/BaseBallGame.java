package com.st.sol;

import java.util.Stack;

public class BaseBallGame {
	
    public int calPoints(String[] operations) {
    	
    	Stack<Integer> stack = new Stack<>();
    	
    	int result = 0;
    	
    	for(String ch : operations) {
    		
    		if(ch.endsWith("+")) {
    			
    			int firstEl = stack.pop();
    			int sum = firstEl+stack.peek();
    			stack.push(firstEl);
    			stack.push(sum);
    		}else if(ch.equals("C")) {
    			stack.pop();
    		}else if(ch.equals("D")) {
    			int mul = 2*stack.peek();
    			stack.push(mul);
    		} else {
    			stack.push(Integer.valueOf(ch));
    		}
    		
    		
    	}
    	
    	while(!stack.isEmpty()) {
    		result += stack.pop();
    	}
    	
		return result;      
    }

}
