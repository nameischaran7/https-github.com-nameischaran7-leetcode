class Solution {
    public int strStr(String text, String pat) {
        if(pat.length()>text.length())return -1;
        int lps[]=build(pat);
        int j=0;
        int i=0;
        while(i<text.length()){
            while(j<pat.length() &&  i< text.length() && text.charAt(i)==pat.charAt(j)){
                i++;
                j++;
            }
        
            if(j==pat.length())return i-j;
            if(j==0)i++;
            else
            j=lps[j-1];
           
        }
        return -1;
    }
    public int[] build(String pat){
        int lps[]=new int[pat.length()];
        int len=0;
        for(int i=1;i<pat.length();i++){
            if(pat.charAt(len)==pat.charAt(i))len++;
            else{
                while(len>0 && pat.charAt(len)!=pat.charAt(i))len=lps[len-1];
                if(pat.charAt(len) == pat.charAt(i))
                len++;  
            }
            lps[i]=len;
        }
        return lps;
    }
}