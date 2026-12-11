class Solution {
public:
    int pathSum(TreeNode* root, int targetSum) {
        unordered_map<long long, int> prefixCount;
        prefixCount[0] = 1; 
        return dfs(root, 0, targetSum, prefixCount);
    }

private:
    int dfs(TreeNode* node, long long currSum, int targetSum, unordered_map<long long, int>& prefixCount) {
        if (!node) return 0;

        currSum += node->val;

        
        int count = prefixCount[currSum - targetSum];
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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        dfs(root,ans,0);
        return ans;
    }
    void dfs(TreeNode root,List<List<Integer>> ans, int level ){
        if(root==null) return;
        if(level==ans.size()){
            ans.add(new ArrayList<>());
        }
        ans.get(level).add(root.val);
        dfs(root.left,ans,level+1);
        dfs(root.right,ans,level+1);

    }
}
        prefixCount[currSum]++;

        count += dfs(node->left, currSum, targetSum, prefixCount);
        count += dfs(node->right, currSum, targetSum, prefixCount);

        prefixCount[currSum]--;

        return count;
    }
};