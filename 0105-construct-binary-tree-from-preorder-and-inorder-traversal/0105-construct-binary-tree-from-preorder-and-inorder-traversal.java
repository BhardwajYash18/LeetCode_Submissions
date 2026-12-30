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
class Solution {
    HashMap<Integer, Integer> map = new HashMap<>();
    int idx = 0;
    private TreeNode helper(int[] preorder, int s, int f){
        if (s > f) return null;
        TreeNode node = new TreeNode(preorder[idx]);
        int m = map.get(preorder[idx++]);
        node.left = helper(preorder, s, m - 1);
        node.right = helper(preorder, m + 1, f);
        return node;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        return helper(preorder, 0, inorder.length-1);
    }
}