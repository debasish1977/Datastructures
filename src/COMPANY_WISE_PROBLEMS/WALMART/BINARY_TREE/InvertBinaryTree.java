package COMPANY_WISE_PROBLEMS.WALMART.BINARY_TREE;

import java.util.ArrayDeque;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

//Clarifying questions
//Can the root be null or empty?
//Can the tree be reversed or skwed?
//Can I modify the existing tree or should I return a new tree?

//Approach
//I will solve this using recursive DFS
//If the current node is null, return null
//Then I will swap left & right children
//Recursively invert both the subtrees
//Return the original root

//Time Complexity: O(N)
//Space Complexity: O(h)

class Solution {
    //    public TreeNode invertTree(TreeNode root){
    //      if(root==null)
    //        return null;
    //      TreeNode temp = root.left;
    //      root.left = root.right;
    //      root.right = temp;
    //      invertTree(root.left);
    //      invertTree(root.right);
    //      return root;
    // }
    //Solve without recursion
    //I will implement using iterative DFS
    // public TreeNode invertTree(TreeNode root){
    //     if(root==null)return null;
    //     Deque<TreeNode> stack = new ArrayDeque<>();
    //     stack.push(root);
    //     while(!stack.isEmpty()){
    //         TreeNode current = stack.pop();
    //         TreeNode temp = current.left;
    //         current.left = current.right;
    //         current.right = temp;
    //         if(current.right!=null){
    //             stack.push(current.right);
    //         }
    //         if(current.left!=null){
    //             stack.push(current.left);
    //         }
    //     }
    //     return root;
    // }
    //BFS Solution
    //Time complexity: O(N)
    //Space Complexity: O(W)

public class InvertBinaryTree {
    public TreeNode invertTree(TreeNode root){
        if(root==null)return null;
        Queue<TreeNode> queue = new ArrayDeque();
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode current = queue.poll();
            TreeNode temp = current.left;
            current.left = current.right;
            current.right = temp;
            if(current.left != null){
                queue.offer(current.left);
            }
            if(current.right !=null){
                queue.offer(current.right);
            }
        }
        return root;
    }
}
}
