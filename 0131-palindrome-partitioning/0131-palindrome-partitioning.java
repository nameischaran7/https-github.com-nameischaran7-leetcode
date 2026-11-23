class Solution {
    List<List<String>> res=new LinkedList<>();
    public List<List<String>> partition(String s) {
        find(s,0,new LinkedList<String>(),new StringBuilder());
        return res;
    }
    public void find(String s,int i,List<String> l,StringBuilder sb){
        if(i==s.length()){
            res.add(new LinkedList<>(l));
            return;
        }
        for(int j=i;j<s.length();j++){
            sb.append(s.charAt(j));
            if(isPalindrome(sb)){
                l.add(sb.toString());
                find(s,j+1,l,new StringBuilder());
                l.remove(l.size()-1);
            }
            
        }
    }
    public boolean isPalindrome(StringBuilder s){
        int n=s.length();
        for(int i=0;i<n/2;i++)if(s.charAt(i)!=s.charAt(n-i-1))return false;
        return true;
    }
}