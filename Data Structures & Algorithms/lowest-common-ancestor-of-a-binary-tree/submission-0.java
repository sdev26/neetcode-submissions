/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null)
            return null;
        if(root.val==p.val||root.val==q.val)
            return root;
        TreeNode leftval=lowestCommonAncestor(root.left,p,q);
        TreeNode rightval=lowestCommonAncestor(root.right,p,q);
        if(leftval!=null&&rightval!=null)
            return root;
        return (leftval==null)?rightval:leftval;
    }
}