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
    public boolean findTarget(TreeNode root, int k) {
        HashSet<Integer> set = new HashSet<>();
        return solve(root, k, set);
    }
    public boolean solve(TreeNode root, int k, HashSet<Integer> set){
        if(root==null){
            return false;
        }
        int comp = k-root.val; //complement
        if(set.contains(comp)){
            return true;
        }
        set.add(root.val); //adding for future ref to make pair
        return solve(root.left,k,set) || solve(root.right,k,set);
    }
}