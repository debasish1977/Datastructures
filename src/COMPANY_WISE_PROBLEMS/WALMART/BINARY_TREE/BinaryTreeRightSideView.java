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
// Can the root be null? Should I return an empty list?
// Should the result be ordered from top to bottom?
// Can node values be positive, negative or zero?
// Can the tree contain duplicate values?
// Can the tree be balanced or skewed?
// What is the maximum number of nodes?

//Approach
// 1. Initialize a result list.
// 2. If root is null, return the empty list.
// 3. Initialize a FIFO queue and enqueue the root.
// 4. While the queue is not empty:
//    a. Capture the current level size.
//    b. Process exactly levelSize nodes.
//    c. If the current node is the last node
//       of the level, add its value to the result.
//    d. Enqueue its left child if non-null.
//    e. Enqueue its right child if non-null.
// 5. Return the result.

//Time Complexity: O(N)
//Space Complexity: O(W)

    import BinaryTree.TreeNode;

    import java.util.ArrayDeque;
    import java.util.ArrayList;
    import java.util.List;
    import java.util.Queue;

public class BinaryTreeRightSideView {
    //BFS Level order traversal
    public List<Integer> rightSideView(TreeNode root){
        List<Integer> result = new ArrayList<>();
        if(root==null)return result;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i=0;i<size;i++){
                TreeNode current = queue.poll();
                if(i==size-1){
                    result.add(current.val);
                }
                if(current.left!=null)
                {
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
