package com.bt.sol;

import java.util.*;


public class BinaryTreeInorderTraversal {
	
    public List<Integer> inorderTraversal(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<>();
        pre(root, list);
        return list;
        		        
    }
    
    void pre(TreeNode root, List result) {
    	
    	if(root==null) {
    		return;
    		
    	}
    	
    	pre(root.left, result);
    	result.add(root.val);
    	pre(root.right, result);
    }

}
