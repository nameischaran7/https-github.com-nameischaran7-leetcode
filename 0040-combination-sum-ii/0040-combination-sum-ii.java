class Solution {
    int prev=-1;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(candidates);
        bt(res,new ArrayList<>(),candidates,0,target);
        return res;}
    public void bt(List<List<Integer>> res,List<Integer> l,int[] candidates,int i,int target){
        if(target==0){
            res.add(new ArrayList<>(l));
            return;
        }
        for(int j=i;j<candidates.length;j++){
            if(candidates[j]>target)return;
            if(candidates[j]==prev)continue;
            
            l.add(candidates[j]);
            bt(res,l,candidates,j+1,target-candidates[j]);
            l.remove(l.size()-1);
            prev=candidates[j];
            
            
        }

    }
}
































        // List<Integer> l=new ArrayList<>();
        // for(int i:candidates)l.add(i);
        // l.add(0);
        // List<List<Integer>> res=new ArrayList<>();
        // for(int i:candidates){
        //     int f=target/i;
        //     int rem=target%i;
        //     if(l.contains(rem)){
        //         List<Integer> a=new ArrayList<>();
        //         while(f-->0)a.add(i);
        //         if(rem!=0)a.add(rem);
        //         res.add(a);
        //     }
        //     else {
        //         int c=0;
        //         int temp=i;
                
        //         while(target/i>0  ){
            
        //     c++; 
        //     rem=target%i;
        //     if(l.contains(rem)){
        //         List<Integer> a=new ArrayList<>();
        //         while(c-->0)a.add(temp);
        //         if(rem!=0)a.add(rem);
        //         res.add(a);
        //         }
        //          i+=i;
        //     }
            
        // }}
        // return res;
    