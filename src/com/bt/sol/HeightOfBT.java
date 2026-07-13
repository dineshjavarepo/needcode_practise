package com.bt.sol;

public class HeightOfBT {
	
	public int height(TreeNode treeNode) {
		
		if(treeNode==null) {
			return 0;
		}
		
		return 1+Math.max(height(treeNode.left), height(treeNode.right));
	}

}
