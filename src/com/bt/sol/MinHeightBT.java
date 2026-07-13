package com.bt.sol;

public class MinHeightBT {
	
	public int minHeight(TreeNode root) {
		
		if(root==null) {
			return 0;
		}
		
		if(root.left==null)
			return 1+minHeight(root.right);
		
		if(root.right==null)
			return 1+minHeight(root.left);
		
		return 1+Math.min(minHeight(root.left), minHeight(root.right));
	}

}
