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
// What should I return if the root is null?
// Can node values be positive, negative or zero?
// Can the tree contain duplicate values?
// Can the tree be balanced or skewed?
// Should nodes within each level be returned from left to right?
// What is the maximum number of nodes?

// Approach:
//
// I will solve this using BFS level order traversal
// because BFS processes nodes level by level.
//
// 1. Initialize a result list and a FIFO queue.
//
// 2. If the root is null, return the empty result.
//
// 3. Add the root node to the queue.
//
// 4. While the queue is not empty:
//
//    a. Capture the current queue size as levelSize.
//       This represents the number of nodes at
//       the current level.
//
//    b. Initialize a list for the current level.
//
//    c. Process exactly levelSize nodes.
//
//       - Poll the first node from the queue.
//       - Add its value to the current level list.
//       - Enqueue its left child if not null.
//       - Enqueue its right child if not null.
//
//    d. Add the completed level list to the result.
//
// 5. Return the result.

//Time Complexity: O(N)
//Space Complexity: O(N)


class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root==null)return result;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int levelSize = queue.size();
            List<Integer> nodeValueList = new ArrayList<>(levelSize);
            for(int i=0;i<levelSize;i++){
                TreeNode current = queue.poll();
                nodeValueList.add(current.val);
                if(current.left!=null){
                    queue.offer(current.left);
                }
                if(current.right!=null){
                    queue.offer(current.right);
                }
            }
            result.add(nodeValueList);
        }
        return result;
    }
}