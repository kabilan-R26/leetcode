class Solution {
    int solve(String s,String s2,int index1,int index2,int[][] dp){
        if(index1<0 || index2<0){
            return 0;
        }
        if(dp[index1][index2]!=-1){
            return dp[index1][index2];
        }
        if(s.charAt(index1)==s2.charAt(index2)){
            return dp[index1][index2]=1+solve(s,s2,index1-1,index2-1,dp);
        }
        return dp[index1][index2]=Math.max(solve(s,s2,index1-1,index2,dp),solve(s,s2,index1,index2-1,dp));
    }
    public int longestPalindromeSubseq(String s) {
        String s2=new StringBuilder(s).reverse().toString();
        int n=s.length();
        int[][] dp=new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        int n1=s2.length();
        return solve(s,s2,n-1,n1-1,dp);
    }
}