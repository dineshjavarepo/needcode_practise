package com.st.sol;

import java.util.Stack;

public class SimplifyPath {
	
	 public String simplifyPath(String path) {
		 
		 Stack<String> stack = new Stack<>();
		 String[] paths = path.split("/");
		 
		 for(String paths1: paths) {
			 
			 if(paths1.equals(".") || paths1.equals("")) {
				 continue;
			 }else if(paths1.equals("..")) {
				 if(!stack.empty()) {
					 stack.pop();
				 }
			 }else {
				 stack.push(paths1);
			 }
		 }
		 
	       return "/"+String.join("/", stack); 
	 }

}
