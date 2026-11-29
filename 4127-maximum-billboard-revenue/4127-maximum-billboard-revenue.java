class Solution {
    public long maxRevenue(int[] position, int[] revenue, int gap, int boost) {
        
        int n=position.length;
        
        long pre[]=new long[n+1];
        long suff[]=new long[n+1];
        for(int i=0;i<n;i++){
            int j=floor(position,position[i]-gap,i);
            pre[i+1]=Math.max(
                pre[i],revenue[i]+pre[j+1]
            );
        }
        for(int i=n-1;i>=0;i--){
            int j=ceil(position,position[i]+gap,i+1);
            suff[i]=Math.max(
                suff[i+1],revenue[i]+suff[j]
            );
        }
        
        long max=pre[n];
      
        for(int i=0;i<n;i++){
            int gl=position[i]-2*gap;
            int l=floor(position,gl,i);
            int gr=position[i]+2*gap;
            int r=ceil(position,gr,i+1);
            long curr=1L*revenue[i]*boost+pre[l+1]+suff[r];
            max=Math.max(max,curr);
        }
        return max;
    }
    public int floor(int[] position,int x,int n){
        int f=-1;
        int l=0,h=n-1;
        while(l<=h){
            int m=l+(h-l)/2;
            if(position[m]<=x){
                f=m;
                l=m+1;
            }
            else h=m-1;
        }
        return f;
    }
    public int ceil(int[] position,int x,int n){
        int c=position.length;
        int l=n,h=position.length-1;
        while(l<=h){
            int m=l+(h-l)/2;
            if(position[m]>=x){
                c=m;
                h=m-1;;
            }
            else l=m+1;
          
        }
        return c;
    }
}
   
        

