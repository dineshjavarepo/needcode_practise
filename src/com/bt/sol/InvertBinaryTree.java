package com.bt.sol;

public class InvertBinaryTree {
	
	  public TreeNode invertTree(TreeNode root) {
		  
		  if(root==null) {
			  return null;
		  }
		  
		  TreeNode temp = root.left;
		  root.left = invertTree(root.right);
		  root.right = temp;
		  return root;
		  
	  }

}
