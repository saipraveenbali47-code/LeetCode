class Solution {
    public int minCost(int n, int[] cost){
        if(n == 0 || n == 1) return 0;
        return Math.min((minCost(n - 1, cost) + cost[n - 1]), (minCost(n - 2, cost) + cost[n - 2]));
    }
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        // return minCost(n, cost);
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 0;
        for(int i = 2; i <= n; i ++){
            dp[i] = Math.min(dp[i -1] + cost[i - 1], dp[i - 2] + cost[i - 2]);
        }
        return dp[n];
    }
}