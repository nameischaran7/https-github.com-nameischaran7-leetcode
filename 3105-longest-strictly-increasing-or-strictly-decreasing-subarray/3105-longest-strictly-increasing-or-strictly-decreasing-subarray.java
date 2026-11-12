class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int inc=1;
        int dec=1;
        int incm=1;
        int decm=1;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]>nums[i+1]){
                inc++;
            }
            else inc=1;
            if(nums[i]<nums[i+1]){
                dec++;
            }
            else dec=1;
            incm=Math.max(inc,incm);
            decm=Math.max(dec,decm);
        }
        return Math.max(incm,decm);
    }
}