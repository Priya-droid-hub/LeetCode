
class Solution {

    // This function checks whether the tree is balanced
    // and returns the height of the tree.
    // If the tree is NOT balanced, it returns -1.

    private int dfs(TreeNode root) {

        // BASE CASE:
        // If the node is null, it means we reached an empty child.
        // Height of an empty tree is 0.
        if (root == null) {
            return 0;
        }

        // STEP 1: Calculate the height of the LEFT subtree.
        // Recursively go to the left child and find its height.
        int leftHeight = dfs(root.left);

        // If the left subtree is already unbalanced,
        // no need to check further. Return -1 immediately.
        if (leftHeight == -1) {
            return -1;
        }

        // STEP 2: Calculate the height of the RIGHT subtree.
        // Recursively go to the right child and find its height.
        int rightHeight = dfs(root.right);

        // If the right subtree is already unbalanced,
        // return -1 immediately.
        if (rightHeight == -1) {
            return -1;
        }

        // STEP 3: CHECK BALANCE CONDITION.
        // For a balanced tree, the height difference
        // between left and right subtrees must be <= 1.
        //
        // Math.abs() gives the positive difference.
        // If the difference is greater than 1,
        // the current node is unbalanced.
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        // STEP 4: RETURN HEIGHT.
        // Take the maximum height of left and right subtrees
        // and add 1 for the current node.
        //
        // This height will be used by the parent node.
        return Math.max(leftHeight, rightHeight) + 1;
    }

    // Main function: checks whether the binary tree is balanced.
    public boolean isBalanced(TreeNode root) {

        // If dfs() returns -1, the tree is unbalanced (false).
        // Otherwise, the tree is balanced (true).
        return dfs(root) != -1;
    }
}
