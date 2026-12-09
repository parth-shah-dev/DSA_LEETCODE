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

        prefixCount[currSum]++;

        count += dfs(node->left, currSum, targetSum, prefixCount);
        count += dfs(node->right, currSum, targetSum, prefixCount);

        prefixCount[currSum]--;

        return count;
    }
};