class Solution {
    public int maxSelectedElements(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int dp[]=new int[1000001];
        int res=1;
        for(int num:nums){
            int a=dp[num-1]+1;
            int b=dp[num]+1;
            dp[num]=Math.max(dp[num],a);
            dp[num+1]=Math.max(dp[num+1],b);
            res=Math.max(res,Math.max(dp[num],dp[num+1]));
        }
        return res;
    }
}