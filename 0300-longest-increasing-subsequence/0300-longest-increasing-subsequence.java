class Solution {
    public int solve(int i, int n, int prev, int[] nums){
        if(i == n) return 0;
        int skip = solve(i + 1, n, prev, nums);
        int take = 0;
        if( prev == -1 || nums[i] > nums[prev]){
             take = 1 + solve(i + 1, n, i, nums);
        }
        return Math.max(skip, take);
    }
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        if(n == 1) return 1;
        // return solve(0, n, -1, nums);
        int[] dp = new int[n + 1];
        int ans = 0;
        Arrays.fill(dp, 1);
        for(int i = 1; i < n; i ++){
            for(int j = 0; j < i; j ++){
                if(nums[j] < nums[i]) dp[i] = Math.max(dp[i], dp[j] + 1);
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}