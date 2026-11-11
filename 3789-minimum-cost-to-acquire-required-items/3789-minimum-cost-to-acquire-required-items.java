class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        long res=1L*Math.max(need1,need2)*costBoth;
        if(need1<need2){
            res=Math.min(res,1L*need1*costBoth+1L*(need2-need1)*cost2);
        }
        else if(need2<need1){
            res=Math.min(res,1L*need2*costBoth+1L*(need1-need2)*cost1);
        }
        res=Math.min(res,1L*need1*cost1+1L*need2*cost2);
        return res;
    }
}