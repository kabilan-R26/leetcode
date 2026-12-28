class Solution {
    int solve(int index1,int index2,int[][] dp,String text1,String text2){
        if(index1<0||index2<0){
            return 0;
        }
        if(dp[index1][index2]!=-1){
            return dp[index1][index2];
        }
        
        if(text1.charAt(index1)==text2.charAt(index2)){
            return dp[index1][index2]=1+solve(index1-1,index2-1,dp,text1,text2);
        }
        return dp[index1][index2]=Math.max(solve(index1-1,index2,dp,text1,text2),solve(index1,index2-1,dp,text1,text2));

    }
    public int longestCommonSubsequence(String text1, String text2) {
        int n1=text1.length();
        int n2=text2.length();
        int[][] dp=new int[n1][n2];
        for(int i=0;i<n1;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(n1-1,n2-1,dp,text1,text2);
    }
}