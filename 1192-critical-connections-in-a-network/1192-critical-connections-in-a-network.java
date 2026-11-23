class Solution {
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> con) {
        List<List<Integer>> res=new LinkedList<>();
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)adj.add(new ArrayList<>());
        for(List<Integer> l:con){
            adj.get(l.get(0)).add(l.get(1));
            adj.get(l.get(1)).add(l.get(0));
        }
        int d[]=new int[n];
        int ld[]=new int[n];
        int vis[]=new int[n];
        dfs(0,0,-1,d,ld,res,adj,vis);
        return res;
    }
    public void dfs(int u,int i,int v,int[] d,int[] ld,List<List<Integer>> res,List<List<Integer>> adj,int[] vis){
        d[u]=i;
        ld[u]=i;
        i++;
        int c=0;
        List<Integer> l=adj.get(u);
        for(int x:l){
            if(x==v)continue;
            if(vis[x]==0){
                c++;
                vis[x]=1;
                dfs(x,i,u,d,ld,res,adj,vis);
                ld[u] = Math.min(ld[u], ld[x]);
                if (ld[x] > d[u]) {
                    res.add(Arrays.asList(u, x));
            }
            }
            else{
                ld[u]=Math.min(ld[u],d[x]);
            }
        }
    }
}