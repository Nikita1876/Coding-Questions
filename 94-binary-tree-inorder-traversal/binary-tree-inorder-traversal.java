class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {

        List<Integer> ans = new ArrayList<>();

        inorderTraversal(root, ans);

        return ans;
    }

    public void inorderTraversal(TreeNode root, List<Integer> ans) {

        if (root == null) {
            return;
        }

        // 1. Left
        inorderTraversal(root.left, ans);

        // 2. Root
        ans.add(root.val);

        // 3. Right
        inorderTraversal(root.right, ans);
    }
}