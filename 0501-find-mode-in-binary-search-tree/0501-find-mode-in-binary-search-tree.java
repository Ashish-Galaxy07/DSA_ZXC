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
    public int[] findMode(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<>();
        inorder(root, list);

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<list.size(); i++){
            map.put(list.get(i), map.getOrDefault(list.get(i),0)+1);
        }

        int max = 0;
        for(int freq : map.values()){
            max = Math.max(max,freq);
        }

        ArrayList<Integer> ans = new ArrayList<>();
        for(int key : map.keySet()) {
            if(map.get(key)==max) {
                ans.add(key);
            }
        }
        
        int[] result = new int[ans.size()];
        for(int i=0; i<ans.size(); i++) {
            result[i] = ans.get(i);
        }
        return result;      
    }

    public void inorder(TreeNode root, ArrayList<Integer> list){
        if(root==null){
            return;
        }
        inorder(root.left, list);
        list.add(root.val);
        inorder(root.right, list);
    }
}