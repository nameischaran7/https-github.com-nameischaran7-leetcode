class Solution {
    public int countValidStrings(int n, int k) {
        long res=1;
        int mod=1000000007;
        for(int i=0;i<k;i++){
            res=(res*26)%mod;
        }
        int r=n-k;
        while(r-->0)res=(res*25)%mod;
        return (int)res;
    }
}