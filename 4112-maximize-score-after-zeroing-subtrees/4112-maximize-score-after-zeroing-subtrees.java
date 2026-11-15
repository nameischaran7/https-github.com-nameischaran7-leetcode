class Solution {
    public int maxScore(int[] parent, int[] op, int[] score) {
        
        int n=parent.length;
        List<Integer>[] l=new ArrayList[n];
        int dp[]=new int[n];
        for(int i=0;i<n;i++){
            l[i]=new ArrayList<>();
        }
        for(int i=1;i<n;i++){
            l[parent[i]].add(i);
        }
        int res=0;
        for(int i=0;i<n;i++){
            if(op[i]==0){
                
            }
        }
        return dfs(0,l,op,score,dp);
    }
    public int dfs(int u,List<Integer>[] l,int[] op,int[] score,int[] dp){
        if(l[u].isEmpty())return dp[u]=score[u];
        int sum=0;
        int min=Integer.MAX_VALUE;
        for(int v:l[u]){
            int sc=dfs(v,l,op,score,dp);
            sum+=sc;
            min=Math.min(min,sc);
        }
        if(op[u]==0){
            dp[u]=score[u]+sum-Math.min(0,min);
        }
        else dp[u]=score[u]+sum-min;
        return dp[u];
    }
}