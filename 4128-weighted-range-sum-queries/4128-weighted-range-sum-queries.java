class Solution {
    class Node{
        long tree[];
        int n;
        Node(long[] arr){
            n=arr.length;
            tree=new long[4*n];
            build(1,0,n-1,arr);
        }
        void build(int i,int s,int e,long[] nums){
            if(s==e){
                tree[i]=nums[s];
                return;
            }
            int m=s+(e-s)/2;
            build(2*i,s,m,nums);
            build(2*i+1,m+1,e,nums);
            tree[i]=tree[2*i]+tree[2*i+1];
        }
        void update(int i,int s,int e,int idx,long val){
            if(s==e){
                tree[i]=val;
                return;
            }
            int m=s+(e-s)/2;
            if(idx<=m)update(2*i,s,m,idx,val);
            else update(2*i+1,m+1,e,idx,val);
            tree[i]=tree[2*i]+tree[2*i+1];
        }
        long query(int i,int s,int e,int l,int r){
            if(r<s || l>e)return 0;
            if(l<=s && r>=e)return tree[i];
            int m=s+(e-s)/2;
            return query(2*i,s,m,l,r)+query(2*i+1,m+1,e,l,r);
        }
    }
    public List<Long> rangeWeightedSum(int[] num, int[][] queries) {
        int n=num.length;
        long[] warr=new long[n];
        for(int i=0;i<n;i++)warr[i]=1L*i*num[i];
        long[] nums=new long[n];
        for(int i=0;i<n;i++)nums[i]=num[i];
        Node tree1=new Node(nums);//nums[i];
        Node tree2=new Node(warr);//i*nums[i];
        List<Long> res=new LinkedList<>();
        int s=0,e=n-1;
        for(int [] q:queries){
            if(q[0]==2){
                int l=q[1];
                int r=q[2];
                long re=tree2.query(1,s,e,l,r)-1L*(l-1)*tree1.query(1,s,e,l,r);
                res.add(re);
            }
            else{
                int idx=q[1];
                int val=q[2];
                tree1.update(1,s,e,idx,val);
                tree2.update(1,s,e,idx,(long)idx*val);
            }
        }
        return res;
    }

}