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

//Clarifying questions
// Can the root be null, and should I return an empty list in that case?
// Can the tree contain duplicate or negative values?
// Can the tree be skewed or unbalanced?
// Should the visible nodes be returned from top to bottom?
// What is the maximum number of nodes?


// Approach
// I will solve this problem using Breadth-First
// Search with a FIFO queue.
// 1. Initialize the result list.
// 2. If the root is null, return the empty list.
// 3. Initialize a queue and enqueue the root.
// 4. While the queue is not empty:
//    a. Capture the current queue size,
//       representing the number of nodes
//       belonging to the current level.
//    b. Process exactly levelSize nodes.
//    c. Dequeue the current node.
//    d. If the current node is the last node
//       at this level, add its value to result.
//    e. Enqueue its left and right children
//       if they are not null.
// 5. Return the result.
// Time Complexity: O(N)
// Auxiliary Space Complexity: O(W)
// W = Maximum width of the binary tree.

    import BinaryTree.TreeNode;

    import java.util.ArrayDeque;
    import java.util.ArrayList;
    import java.util.List;
    import java.util.Queue;

public class BinaryTreeRightSideView {
    //BFS Level order traversal
    public List<Integer> rightSideView(TreeNode root){
        List<Integer> result = new ArrayList<>();
        if(root==null){
            return result;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int levelSize = queue.size();
            for(int i=0;i<levelSize;i++){
                TreeNode current = queue.poll();
                if(i==levelSize-1){
                    result.add(current.val);
                }
                if(current.left != null){
                    queue.offer(current.left);
                }
                if(current.right!=null){
                    queue.offer(current.right);
                }
            }
        }
        return result;
    }
}
