class Solution {
    int solve(int ind,int[] cost,int[] dp){
        if(dp[ind]!=-1){
            return dp[ind];
        }
        if(ind==0){
            return cost[0];
        }
        if(ind==1){
            return cost[ind];
        }
        int left=cost[ind]+solve(ind-1,cost,dp);
        int right=cost[ind]+solve(ind-2,cost,dp);
        
        return dp[ind]=Math.min(left,right);
    }
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return Math.min(solve(n-1,cost,dp),solve(n-2,cost,dp));
    }
}