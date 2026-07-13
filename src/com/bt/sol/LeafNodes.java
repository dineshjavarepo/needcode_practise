package com.bt.sol;

import java.util.ArrayList;
import java.util.List;

public class LeafNodes {
	
	public boolean isLeaf(TreeNode root) {
		
		if(root==null)
			return false;
		
		if(root.left==null && root.right==null){
			return true;
		}
		
		return isLeaf(root.left) || isLeaf(root.right);
		
	}
	
	public int countLeafNodes(TreeNode root) {
		
		if(root==null) {
			return 0;
		}
		
		if(root.left==null && root.right==null)
			 return 1;
		
		return countLeafNodes(root.left)+countLeafNodes(root.right);
	}
	
	
	public List<Integer> collectLeafNodes(TreeNode root){
		
		List<Integer> result = new ArrayList<>();
		
		returnList(root, result);
		return result;
				
	}
	
	public void returnList(TreeNode root, List<Integer> result) {
		
		if(root == null)
			return;
		
		if(root.left==null && root.right==null) {
			result.add(root.val);
		    return;
		}		
		    
		returnList(root.left, result);
		returnList(root.right, result);    
						
	}
	
	public int sumOfLeafNode(TreeNode root) {
		
		if(root==null) {
			return 0;
		}
		
		if(root.left==null && root.right==null) {
			return root.val;
		}
		
		return sumOfLeafNode(root.left) + sumOfLeafNode(root.right);
	}
	
	public int sumLeftLeafNode(TreeNode root) {
		
		if(root == null)
			return 0;
		
		int sum=0;
		
		if(root.left!=null && root.left.left==null && root.left.right==null) {
			sum += root.left.val;
		}
		
		return sumLeftLeafNode(root.left)+sumLeftLeafNode(root.right);
	}
	
	public TreeNode removeLeafNodes(TreeNode root) {
		
		if(root == null)
			return null;
		
		if(root.left==null && root.right==null)
			return null;
		
		root.left = removeLeafNodes(root.left);
		root.right = removeLeafNodes(root.right);
		
		return root;
								
	}
	
	TreeNode deepset = null;
	int maxDeep=-1;
	
	public TreeNode findDeepestLeftNode(TreeNode root) {
		
		dfs(root, 0);
		return deepset;
		
	}
	
	public void dfs(TreeNode node, int deep) {
		
		if(node == null)
			return ;
		
		if(node.left==null && node.right==null) {
			if(deep > maxDeep) {
				maxDeep = deep;
				deepset = node;
			}
		}
		
		dfs(node.left, deep+1);
		
		dfs(node.right, deep+1);
		
	}
	
	
	public int countLeftLeafNode(TreeNode root) {
		
		if(root==null) {
			return 0;
		}
		
		int count=0;
		
		if(root.left!=null && root.left.left==null && root.left.right==null) {
			count= 1;
		}
		
		return count+countLeftLeafNode(root.left)+countLeftLeafNode(root.right);
		
	}

}
