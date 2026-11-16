class Solution {
    public String digitSum(String s, int k) {
        StringBuilder sb=new StringBuilder(s);
        while(sb.length()>k){
            StringBuilder temp=new StringBuilder("");
            for(int i=0;i<sb.length();i++){
                int c=0;
                int sum=0;
                while(i<sb.length() && c<k){
                    sum+=sb.charAt(i)-'0';
                    i++;
                    c++;
                }
                temp.append(sum);
                i--;
            }
            sb=temp;
            
        }
         
        return sb.toString();
    }
}