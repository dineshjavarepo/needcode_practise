package com.st.sol;

import java.util.Stack;

public class ImplQueueUsingStack {
	
	   Stack<Integer> instack = new Stack<>();
	   Stack<Integer> outstack = new Stack<>();
	   
	
	    public ImplQueueUsingStack() {
	        
	    }
	    
	    public void push(int x) {
	        instack.push(x);
	      
	    }
	    
	    public int pop() {
	    	if(outstack.isEmpty()) {
	    		while(!instack.empty()) {
	    			outstack.push(instack.pop());
	    		}
	    	}
	    	
	        return outstack.pop();
	    }
	    
	    public int peek() {
	    	if(outstack.isEmpty()) {
	    		while(!instack.empty()) {
	    			outstack.push(instack.pop());
	    		}
	    	}
	    	
	        return outstack.peek();
	    }
	    
	    public boolean empty() {
	        return instack.isEmpty() && outstack.isEmpty(); 
	        	
	    }

}
