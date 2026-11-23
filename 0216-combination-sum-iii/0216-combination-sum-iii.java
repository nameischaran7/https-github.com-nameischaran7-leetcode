class Solution {
    public List<List<Integer>> combinationSum3(int k, int target) {
        List<List<Integer>> res=new ArrayList<>();
        bt(res,new ArrayList<>(),k,1,target);
        return res;}
    public void bt(List<List<Integer>> res,List<Integer> l,int k,int i,int target){
        if(target==0 && k==0){
            res.add(new ArrayList<>(l));
            return;
        }
        if(target==0 || k==0)return;
        for(int j=i;j<=9;j++){
            if(j>target)return;
            l.add(j);
            bt(res,l,k-1,j+1,target-j);
            l.remove(l.size()-1);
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
    