package com.st.sol;

import java.util.Stack;

public class EvaluteReversePolishNotation {
	
	 public int evalRPN(String[] tokens) {
		 
		 
		 Stack<Integer> stack = new Stack<>();
		 
		 for(String str : tokens) {
			 
			 if(str.equals("+")) {
				int a= stack.pop();
				int b= stack.pop();
				stack.push(a+b);
			 }else if(str.equals("*")) {
				 stack.push(stack.pop()*stack.pop());
			 }else if(str.equals("-")) {
				 int b= stack.pop();
				 int a = stack.pop();
				 stack.push(a-b);	 	 
			 }else if(str.equals("/")){
				 int b= stack.pop();
				 int a = stack.pop();
				 stack.push(a/b);
			 }else {
				 stack.push(Integer.valueOf(str));
			 }
			 
		 }
		return stack.pop();
	        
	 }

}
