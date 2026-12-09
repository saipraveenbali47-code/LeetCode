class Solution {
    public int maxProfit(int index, int n, int[] nums){
        if(index >= n) return 0;
        int a = nums[index] + maxProfit(index + 2, n, nums);
        int b = maxProfit(index + 1, n, nums); 
        return Math.max(a,b);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = nums[0];
        for(int i = 2; i <= n; i ++){
            int a = nums[i - 1] + dp[i - 2];
            int b = dp[i - 1];
            dp[i] = Math.max(a, b);
        }
        return dp[n];
    }
}