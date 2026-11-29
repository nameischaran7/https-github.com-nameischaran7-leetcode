class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int i:nums)set.add(i);
        for(int s:set){
            int r=0;
            int t=s;
            while(s>0){
                r=r*10+s%10;
                s/=10;
            }
            if(!set.contains(r))return t;
        }
        return -1;
    }
}