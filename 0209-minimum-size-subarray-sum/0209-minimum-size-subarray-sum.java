class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int l=0,r=0;
        int res=n;
        int sum=0;
        int t=0;
        boolean found=false;
        while(r<=n){
            if(sum<target){
                if(r==n)break;
                sum+=nums[r++];}
                
            else {
                found=true;
                sum-=nums[l];
                res=Math.min(r-l,res);
                if(l==r)break;
                else
                l++;
            }
            t=r;
            if(r==n)t--;
        }
        return !found?0:res;
    }
}