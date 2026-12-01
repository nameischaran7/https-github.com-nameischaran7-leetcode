class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long l=1,h=2000000000L;
        long ab=lcm(a,b),bc=lcm(b,c),ca=lcm(c,a),abc=lcm(ab,c);
        while(l<h){
            long m=l+(h-l)/2;
            long f=m/a+m/b+m/c-m/ab-m/bc-m/ca+m/abc;
            if(f<n)l=m+1;
            else h=m;
        }
        return (int)l;
    }
    public long lcm(long a,long b){
        return a/gcd(a,b)*b;
    }
    public long gcd(long a,long b){
        return b==0?a:gcd(b,a%b);
    }
}