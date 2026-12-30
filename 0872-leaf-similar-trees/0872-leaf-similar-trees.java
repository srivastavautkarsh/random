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
    List<Integer> pattern1,pattern2;
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        pattern1=new ArrayList<>();
        recurse(root1, pattern1);
        pattern2=new ArrayList<>(pattern1.size());
        recurse(root2, pattern2);
        return pattern1.equals(pattern2);
    }
    private void recurse(TreeNode root,List<Integer>list){
        if(root==null) return;
        if(root.left==null && root.right==null){
            list.add(root.val);
        }
        recurse(root.left,list);
        recurse(root.right,list);
    }
}