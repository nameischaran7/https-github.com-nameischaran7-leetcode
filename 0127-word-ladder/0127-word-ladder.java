class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<String> q=new LinkedList<>();
        q.offer(beginWord);
        Set<String> set=new HashSet<>(wordList);
        int s=1;
        int c=1;
        while(!q.isEmpty()){
            String x=q.poll();
            s--;
            for(int i=0;i<x.length();i++){
                for(char ch='a';ch<='z';ch++){
                    char[] w=x.toCharArray();
                    w[i]=ch;
                    if(endWord.equals(new String(w)) && set.contains(new String(w)))return c+1;
                    if(set.contains(new String(w))){q.offer(new String(w));
                    set.remove(new String(w));}
                }
            }
            if(s==0){
                s=q.size();
                c++;
            }
        }
        return 0;
    }
}