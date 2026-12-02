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
    public static int rec(int i, int j, int[] nums, TreeNode a) {
        if (i==j) {
            a.val=nums[i];
        } else if (j>i) {
            a.val= nums[(i+j)/2];
            if ((i+j)/2-1-i>=0) {
                a.left = new TreeNode();
                rec(i,(i+j)/2-1,nums,a.left);
            }
            if (j-(i+j)/2-1>=0) {
                a.right = new TreeNode();
                rec((i+j)/2+1,j,nums,a.right);
            }
        }
        return 0;
    }
    public TreeNode sortedArrayToBST(int[] nums) {
     TreeNode root = new TreeNode();
     rec(0,nums.length-1,nums,root);
     return root;
    }
}