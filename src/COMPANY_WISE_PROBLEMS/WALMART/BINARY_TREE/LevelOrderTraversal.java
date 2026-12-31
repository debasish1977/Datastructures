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

//Clarifying question
//Can the root be null or empty? If so should I return an empty list?
//Can the binary tree be unbalanced or completely skewed?
//Can the nodes contain duplicate or negative values?
//Should I return the nodes at level from left to right?
//Should each level be represented as a seperate list?
//What is the maximum no of nodes in the tree?

//Approach
//I will solve this using Breadth First Search(BFS)
// If the root is null, return the empty result list.
// Initialize a FIFO queue and enqueue the root.
// 4. While the queue is not empty:
//    a. Capture the current queue size as levelSize.
//    b. Initialize a list for the current level.
//    c. Process exactly levelSize nodes:
//       i.   Dequeue the current node.
//       ii.  Add its value to the current level list.
//       iii. Enqueue its left child if it exists.
//       iv.  Enqueue its right child if it exists.
//    d. Add the current level list to the result.
// 5. Return the result.

//Time Complexity: O(N)
//Space complexity: O(W)

public class LevelOrderTraversal {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root==null)return result;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            for(int i=0;i<levelSize;i++){
                TreeNode node = queue.poll();
                currentLevel.add(node.val);
                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right !=null){
                    queue.offer(node.right);
                }
            }
            result.add(currentLevel);
        }
        return result;
    }
}
