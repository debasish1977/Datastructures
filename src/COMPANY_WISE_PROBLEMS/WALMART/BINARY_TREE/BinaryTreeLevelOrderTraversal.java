package COMPANY_WISE_PROBLEMS.WALMART.BINARY_TREE;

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

//Clarifying Questions
//Can the root be null?
// Should I return an empty list if the root is null?
// Can the tree contain duplicate or negative values?
// Can the tree be skewed or unbalanced?
// Should nodes at each level be returned from left to right?

//Approach
//I will solve this problem using breadth first search with a FIFO queue
//Initialize the result list
//If the root is null, return empty list
//Initialize a queue and enqueue the root
//While the queue is not empty
// 1. Capture the current queue size, which
//    represents the number of nodes belonging
//    to the current level.
// 2. Initialize a list for the current level.
// 3. Iterate exactly levelSize times.
// 4. Dequeue the current node and add its value
//    to the current level list.
// 5. Enqueue the left and right children if
//    they are not null.

// 6. Add the completed current level to result.

// Repeat until the queue becomes empty.

// Return the result.

//Time Complexity: O(N)
//Space Complexity: O(W)

    import BinaryTree.TreeNode;

    import java.util.ArrayDeque;
    import java.util.ArrayList;
    import java.util.List;
    import java.util.Queue;

public class BinaryTreeLevelOrderTraversal {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root==null){
            return result;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>(levelSize);
            for(int i=0;i<levelSize;i++){
                TreeNode current = queue.poll();
                currentLevel.add(current.val);
                if(current.left!=null){
                    queue.offer(current.left);
                }
                if(current.right!=null){
                    queue.offer(current.right);
                }
            }
            result.add(currentLevel);
        }
        return result;
    }
}
