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
// class Solution {
//     public List<List<Integer>> levelOrder(TreeNode root) {
//         Queue<TreeNode> queue = new LinkedList<>();
//         List<List<Integer>> wrapList = new LinkedList<>();
//         if (root == null) {
//             return wrapList;
//         }
//         queue.offer(root);
//         while (!queue.isEmpty()) {
//             List<Integer> subList = new LinkedList<>();
//             int levelnum = queue.size();
//             for (int i = 0; i < levelnum; i++) {
//                 if (queue.peek().left != null) {
//                     queue.offer(queue.peek().left);
//                 }
//                 if (queue.peek().right != null) {
//                     queue.offer(queue.peek().right);
//                 }
//                 subList.add(queue.poll().val);
//             }
//             wrapList.add(subList);
//         }
//         return wrapList;
//     }
// }
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        var result = new ArrayList<List<Integer>>();

        dfs(root, result, 0);

        return result;
    }

    private void dfs(TreeNode root,
                     ArrayList<List<Integer>> result,
                     int level) {

        if (root == null) {
            return;
        }

        if (level == result.size()) {
            result.add(new LinkedList<Integer>());
        }

        result.get(level).add(root.val);

        dfs(root.left, result, level + 1);
        dfs(root.right, result, level + 1);
    }
}