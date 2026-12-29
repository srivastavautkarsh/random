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
    Map<Integer,Integer> val2distMap;
    int start=0,max=0;
    public int amountOfTime(TreeNode root, int start) {
        val2distMap=new HashMap<>();
        this.start=start;
        val2distMap.put(root.val,findStartAndUpdateDist(root));
        max=val2distMap.get(root.val);
        //we init max with the distance from root and then check the children
        updateDistance(root.left,root);
        updateDistance(root.right,root);
        //System.out.print(val2distMap.toString());
        return max;
    }
    /**
     * max=Math.max(max,(val2distMap.containsKey(root.val)?
                            val2distMap.get(root.val):
                            val2distMap.get(parent.val)+1));
        
     * @param root
     * @param parent
     */
    private void updateDistance(TreeNode root, TreeNode parent){
        if(root==null) return;
        if(!val2distMap.containsKey(root.val)){
            //System.out.println("parent"+parent.val+","+val2distMap.get(parent.val));
            val2distMap.put(root.val,val2distMap.get(parent.val)+1);
        }
        max=Math.max(max,val2distMap.get(root.val));
        updateDistance(root.left,root);
        updateDistance(root.right,root);     
    }
    private int findStartAndUpdateDist(TreeNode root){
        if(root==null) return -1;
        //System.out.println("order:"+root.val);
        if(root.val==start){
            return 0;
        }
        int left = findStartAndUpdateDist(root.left);
        if(left>=0){
            /*if(val2distMap.containsKey(root.left.val)){
                System.out.println("wtfl"+root.left.val+","+val2distMap.get(root.left.val));
            }*/
            val2distMap.put(root.left.val,left);
            return ++left;
        }
        int rt = findStartAndUpdateDist(root.right);
        if(rt>=0){
            /*if(val2distMap.containsKey(root.right.val)){
                System.out.println("wtfr"+root.right.val+","+val2distMap.get(root.right.val));
            }*/
            val2distMap.put(root.right.val,rt);
            return ++rt;
        }
        return -1;
    }
}