class Solution {
    List<List<String>> res=new ArrayList<>();
    Map<String,List<String>> parents=new HashMap<>();
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Queue<String> q=new LinkedList<>();
        q.offer(beginWord);
        Set<String> words=new HashSet<>(wordList);
        if(!words.contains(endWord))return res;
        boolean found=false;
        while(!q.isEmpty() && !found){
            Set<String> vis=new HashSet<>();
            int s=q.size();
        for(int k=0;k<s;k++){
            String x=q.poll();
            char[] word=x.toCharArray();
            for(int i=0;i<x.length();i++){
                for(char ch='a';ch<='z';ch++){
                    if(word[i]==ch)continue;
                    char old=word[i];
                    word[i]=ch;
                    String next=new String(word);
                    if(words.contains(next)){
                        if(vis.add(next)){
                            q.offer(next);
                        }
                        parents.computeIfAbsent(next,a->new ArrayList<>()).add(x);
                        if(next.equals(endWord))found=true;
                    }
                    word[i]=old;
                }
            }

        }
        words.removeAll(vis);
    }
    if(found){
        List<String> path=new ArrayList<>();
        path.add(endWord);
        backtrack(endWord,beginWord,path);

    }
    return res;
}
public void backtrack(String word,String b,List<String> path){
    if(word.equals(b)){
        List<String> temp=new ArrayList<>(path);
        Collections.reverse(temp);
        res.add(temp);
        return;
    }
    if(!parents.containsKey(word))return;
    for(String p:parents.get(word)){
        path.add(p);
        backtrack(p,b,path);
        path.remove(path.size()-1);

    }
}
}