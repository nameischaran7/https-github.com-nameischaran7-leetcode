class Solution {
    List<List<String>> res=new ArrayList<>();
    public List<List<String>> partition(String s) {
        int n=s.length();
        boolean dp[][]=new boolean[n][n];
        for(int i=n-1;i>=0;i--){
            for(int j=i;j<n;j++){
                if(s.charAt(i)==s.charAt(j)){
                    if(j-i<=2 || dp[i+1][j-1]){
                        dp[i][j]=true;
                    }
                }
            }
        }
        find(0,s,new ArrayList<String>(),dp);
        return res;
    }
    public void find(int i,String s,List<String> l,boolean dp[][]){
        if(i==s.length()){
            res.add(new ArrayList<>(l));
            return;
        }
        for(int j=i;j<s.length();j++){
            if(dp[i][j]){
                l.add(s.substring(i,j+1));
                find(j+1,s,l,dp);
                l.remove(l.size()-1);
            }
        }
    }
}