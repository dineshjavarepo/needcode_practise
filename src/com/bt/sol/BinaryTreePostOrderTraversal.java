package com.bt.sol;

import java.util.*;

public class BinaryTreePostOrderTraversal {

    public List<Integer> postorderTraversal(TreeNode root) {
        
    	List<Integer> result = new ArrayList<>();
    	preOrder(root, result);
    	return result;
    	
    }
    
    void preOrder(TreeNode root, List result) {
    	
    	if(root==null) {
    		return;
    	}
    	
    	preOrder(root.left, result);
    	preOrder(root.right, result);
    	result.add(root.val);
    	
    }
}
