class Solution {
    public int candy(int[] ratings) {
        int n=ratings.length;
        int res[]=new int[n];
        Arrays.fill(res,1);
        Integer ind[]=new Integer[n];
        for(int i=0;i<n;i++)ind[i]=i;
        Arrays.sort(ind,(a,b)->{
            return Integer.compare(ratings[a],ratings[b]);
        });
        for(int i=0;i<n;i++){
            int idx=ind[i];
            if(idx-1>=0){
                if(ratings[idx]>ratings[idx-1])res[idx]=res[idx-1]+1;
            }
            if(idx+1<n){
                if(ratings[idx]>ratings[idx+1])res[idx]=Math.max(res[idx],res[idx+1]+1);
            }
        }
        int ans=0;
        for(int i:res)ans+=i;
        return ans;
    }
}