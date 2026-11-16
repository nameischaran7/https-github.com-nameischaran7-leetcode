class Solution {
    public int countSegments(String s) {
        int c=0;
        int i=0,n=s.length();
        while(i<n){
            if(s.charAt(i)!=' ')c++;
            while(i<n && s.charAt(i)!=' ')i++;
            while(i<n && s.charAt(i)==' ')i++;
        }
        return c;
    }
}