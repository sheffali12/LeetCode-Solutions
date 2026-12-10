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
    public boolean hasPathSum(TreeNode root, int Sum) {
        if(root==null){
            return false;
        }

        //Creating 2 stacks 
        Stack <TreeNode> path = new Stack<>();
        Stack <Integer > SumPath = new Stack<>();

        path.push(root);
        SumPath.push(root.val);

        while(!path.isEmpty()) {
            TreeNode temp = path.pop();
            int tempVal = SumPath.pop();

            if(temp.left == null && temp.right == null && tempVal==Sum){
                return true ;
            }

            if(temp.right!=null){
                path.push(temp.right);
                SumPath.push(temp.right.val + tempVal);
            }

            if(temp.left != null){
                path.push(temp.left);
                SumPath.push(temp.left.val + tempVal);
            }
 
        } 

        return false;
    }
}