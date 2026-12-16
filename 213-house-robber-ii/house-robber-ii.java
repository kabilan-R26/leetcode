class Solution {
    int maximumsum(int[] nums){
        int n1=nums.length;
        int prev=nums[0];
        int prev2=0;
        for(int i=1;i<n1;i++){
                int take=nums[i];
                if(i>1){
                    take+=prev2;
                }
                int notpick=0+prev;
                int curr=Math.max(take,notpick);
                prev2=prev;
                prev=curr;

        }
        return prev;
    }
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        int[] temp1=new int[n-1];
        int[] temp2=new int[n-1];
        int index1=0;
        int index2=0;
        for(int i=0;i<n;i++){
            if(i!=0){
                temp1[index1++]=nums[i];
            }
            if(i!=n-1){
                temp2[index2++]=nums[i];
            }
        }
        int ans1=maximumsum(temp1);
        int ans2=maximumsum(temp2);
        return Math.max(ans1,ans2);
    }
}