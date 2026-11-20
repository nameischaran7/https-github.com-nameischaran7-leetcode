class Solution {
    public String largestPalindromic(String num) {
        int c[]=new int[10];
        for(int i=0;i<num.length();i++)c[num.charAt(i)-'0']++;
        StringBuilder sb=new StringBuilder();
        for(int i=9;i>=0;i--){
            int cnt=c[i]/2;
            if(i==0 && sb.isEmpty())continue;
            for(int j=0;j<cnt;j++)sb.append(i);
            c[i]-=2*cnt;
        }
        
        StringBuilder res=sb.append(new StringBuilder(sb).reverse());
        for(int i=9;i>=0;i--){
            if(c[i]>=1){
                res.insert(res.length()/2,i);
                break;
            }
        }
        return sb.toString();
    }
}