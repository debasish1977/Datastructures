package COMPANY_WISE_PROBLEMS.WALMART.BINARY_TREE;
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

import BinaryTree.TreeNode;

import java.util.Queue;

public class SerializeDeserializeBinaryTree {
    private static final String NULL = "#";
    private static final String DELIMETER = ",";
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serializeHelper(root,sb);
        return sb.toString();

    }

    //Helper method to serialize
    public void serializeHelper(StringBuilder sb,TreeNode node){
        if(node==null){
            sb.append(NULL).append(DELIMETER);
            return;
        }
        sb.append(node.val).append(DELIMETER);
        serializeHelper(sb,node.left);
        serializeHelper(sb,node.right);
    }

    public TreeNode deserialize(String data) {
        Queue<String> tokens = new ArrayDeque<>(Arrays.asList(data.split(DELIMETER)));
        return deserializeHelper(tokens);

    }

    //Helper method to deserialize
    public TreeNode deserializeHelper(Queue<String> tokens){
        String token = tokens.poll();
        if(NULL.equals(token)){
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = deserializeHelper(tokens);
        node.right = deserializeHelper(tokens);
        return node;
    }
}
