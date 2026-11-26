class Solution {
    public boolean canAliceWin(int n) {
        boolean alice=true;
        int x=10;
        while(n>=0){
            n-=x;
            x--;
            alice=!alice;
        }
        return alice;
    }
}