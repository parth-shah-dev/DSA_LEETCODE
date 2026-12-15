class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return new ArrayList<>(); 
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> ll = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                ll.add(node.val);
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            ans.add(ll);
        }

        List<Integer> fans = new ArrayList<>();
        for (int i = 0; i < ans.size(); i++) {
            List<Integer> level = ans.get(i);
            fans.add(level.get(level.size() - 1));
        }

        return fans;
    }
}