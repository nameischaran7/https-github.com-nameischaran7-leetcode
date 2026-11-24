class Solution {
    public int maxLength(int[] nums) {
        int max=1;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int gcd=nums[i];
            int lcm=nums[i];
            int prod=nums[i];
            for(int j=i+1;j<n;j++){
                prod*=nums[j];
                gcd=gcd(gcd,nums[j]);
                lcm=(lcm/gcd(lcm,nums[j]))*nums[j];
                if(prod==lcm*gcd)max=Math.max(max,j-i+1);
            }
        }
        return max;
    }
    public int gcd(int a,int b){
        if(b==0)return a;
        return gcd(b,a%b);
    }
}