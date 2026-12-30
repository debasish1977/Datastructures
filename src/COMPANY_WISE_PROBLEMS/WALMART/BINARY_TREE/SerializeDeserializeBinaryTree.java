//Clarifying questions
//Can the tree be empty?
//Can the tree contain both duplicate or -ve values?
//Is this a arbitrary binary tree or binary search tree?
//Can I choose my own serialization format?
//What is the maximum no of nodes and tree depths?
//Can I assume deserializer recieves valid input from serializer?
//Are there constraints on serialization size or memory size?

//Approach
// We will use Pre-order DFS root --> left --> right
// Serialization algorithm
// If the current node is null, we will append #, and return
// Append the current node's value followed by a comma
// Recusrsively serialize the left substree
// Recusrsively deserialize the right subtree
// Deserialization algorithm
// Split the serialization string into tokens
// If the token is #, return null
// Otherwise, create a tree node
// Recursively construct its left subtree
// Recusrsively construct its right subtree
// Return the newly constructed node

//Time Complexity: O(N)
//Space Complexity: O(N)

//BFS -- Level Order Traversal
/*
1. If the root is null, return "#".
2. Initialize a StringBuilder and a queue.
3. Enqueue the root node.
4. While the queue is not empty, dequeue the current node.
5. If the current node is null, append #, and continue.
6. Otherwise, append its value followed by a comma.
7. Enqueue its left and right children, including null children.
8. Return the serialized string.
*/


public class Codec {
    // private static final String NULL = "#";
    // private static final String DELIMETER = ",";
    // public String serialize(TreeNode root) {
    //     StringBuilder sb = new StringBuilder();
    //     serializeHelper(root,sb);
    //     return sb.toString();

    // }

    // //Helper method to serialize
    // public void serializeHelper(StringBuilder sb,TreeNode node){
    //     if(node==null){
    //         sb.append(NULL).append(DELIMETER);
    //         return;
    //     }
    //     sb.append(node.val).append(DELIMETER);
    //     serializeHelper(sb,node.left);
    //     serializeHelper(sb,node.right);
    // }

    // public TreeNode deserialize(String data) {
    //     Queue<String> tokens = new ArrayDeque<>(Arrays.asList(data.split(DELIMETER)));
    //     return deserializeHelper(tokens);

    // }

    // //Helper method to deserialize
    // public TreeNode deserializeHelper(Queue<String> tokens){
    //    String token = tokens.poll();
    //    if(NULL.equals(token)){
    //      return null;
    //    }
    //    TreeNode node = new TreeNode(Integer.parseInt(token));
    //    node.left = deserializeHelper(tokens);
    //    node.right = deserializeHelper(tokens);
    //    return node;
    // }
    //Using Level Order BFS
    private static final String NULL = "#";
    private static final String DELIMETER = ",";
    public String serialize(TreeNode root) {
        if(root == null) return NULL;
        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode current = queue.poll();
            if(current==null){
                sb.append(NULL).append(DELIMETER);
                continue;
            }
            sb.append(current.val).append(DELIMETER);
            queue.offer(current.left);
            queue.offer(current.right);
        }
        return sb.toString();
    }

    // Deserialize using BFS
    public TreeNode deserialize(String data) {
        if(NULL.equals(data)){
            return null;
        }
        String[] tokens = data.split(DELIMETER);
        TreeNode root = new TreeNode(Integer.parseInt(tokens[0]));
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        int index = 1;
        while(!queue.isEmpty()){
            TreeNode current = queue.poll();
            String left = tokens[index++];
            if(!NULL.equals(left)){
                current.left = new TreeNode(Integer.parseInt(left));
                queue.offer(current.left);
            }
            String right = tokens[index++];
            if(!NULL.equals(right)){
                current.right = new TreeNode(Integer.parseInt(right));
                queue.offer(current.right);
            }
        }
        return root;
    }
}