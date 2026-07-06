package com.bt.sol;

import java.util.*;

public class BinaryTreePreOrderTraversal {
	
	
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        pre(root, result);
        return result;
        
        
    }
    
    void pre(TreeNode root,List result) {
    	
    	if(root==null) {
    		return;
    	}
    	
    	pre(root.right, result);
    	pre(root.left, result);
    	result.add(root.val);
    	
    	
    }

}
