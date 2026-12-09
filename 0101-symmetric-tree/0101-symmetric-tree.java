class Solution {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        return isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode t1, TreeNode t2) {
        // Both null means this branch is symmetric
        if (t1 == null && t2 == null) return true;
        
        // Only one null or values differ means asymmetric
        if (t1 == null || t2 == null || t1.val != t2.val) return false;

        // Compare outer pair and inner pair
        return isMirror(t1.left, t2.right) && isMirror(t1.right, t2.left);
    }
}