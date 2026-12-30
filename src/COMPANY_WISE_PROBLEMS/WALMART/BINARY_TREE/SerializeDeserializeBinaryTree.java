import java.util.List;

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
//Can the root be empty or null?
// Should I return an empty list for an empty tree?
// Should nodes at each level be returned from left to right?
// What is the maximum number of nodes?
// The values can be both +ve and -ve?
// Will the tree be skewed or balanced?

// Approach:
//I will solve this using BFS
// 1. Initialize the result list.
// 2. If the root is null, return the empty result.
// 3. Initialize a FIFO queue and enqueue the root.
// 4. While the queue is not empty:
//    a. Capture the current queue size.
//    b. Initialize a list for the current level.
//    c. Process exactly levelSize nodes.
//    d. Add each node's value to the current level.
//    e. Enqueue its non-null left and right children.
//    f. Add the current level to the result.
// 5. Return the result.

//Time Complexity: O(N)
//Space Complexity: O(W)



class BinaryTreeLevelOrderTraversal {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root ==null)return result;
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