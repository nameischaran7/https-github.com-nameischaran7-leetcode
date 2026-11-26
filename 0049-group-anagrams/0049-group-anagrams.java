class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,Integer> map=new HashMap<>();
        List<List<String>> res=new LinkedList<>();
        int ind=0;
        for(int i=0;i<strs.length;i++){
            char [] c=strs[i].toCharArray();
            Arrays.sort(c);
            String s=String.valueOf(c);
            if(map.containsKey(s))res.get(map.get(s)).add(strs[i]);
            else {map.put(s,ind++);
            List<String> l=new LinkedList<>();
            l.add(strs[i]);
            res.add(l);
            }
        }
        return res;
    }
}