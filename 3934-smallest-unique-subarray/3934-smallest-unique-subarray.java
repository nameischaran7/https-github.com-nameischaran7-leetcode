class Solution { 
    long mod=1000000007;
    long pow[]=new long[100001];
    public int smallestUniqueSubarray(int[] nums) {
         int base=37;
          pow[0]=1;
        for(int i=1;i<=100000;i++)pow[i]=(pow[i-1]*base)%mod;
        int n=nums.length;
        int low=1,high=n;
        while (low < high) {
            int mid = low + (high - low) / 2;

            if (can(nums, mid))
                high = mid;
            else
                low = mid + 1;
        }

        return low;
    }
    public boolean can(int[] nums,int s){
        Map<Long,Integer> map=new HashMap<>();
        long val=0;
        for(int i=0;i<s;i++){
            val=(val+nums[i]*pow[s-i-1])%mod;
        }
        int base=37;
        map.put(val,1);
        for(int i=s;i<nums.length;i++){
            val=((val-nums[i-s]*pow[s-1])%mod+mod)%mod;
            val=(val*base+nums[i])%mod;
            map.put(val,map.getOrDefault(val,0)+1);
        }
        for(long k:map.keySet())if(map.get(k)==1)return true;
        return false;
    }
}