class Solution {
    public String[] assignUmbrella(int[] rain) {
        int a=0,b=0;
        int n=rain.length;
        String res[]=new String[n];
        for(int i=0;i<n-1;i++){
            if(rain[i]==0){
                res[i]="None";
            }
            else if(rain[i]==1 && rain[i+1]==1){
                if(a<=b){
                    res[i]="Alice";
                    a++;
                }
                else {
                    res[i]="Bob";
                    b++;
                }
            }
            else{
                res[i]="Bob";
                b++;
            }
        }
        if(rain[n-1]==1)res[n-1]="Bob";
        else res[n-1]="None";
        return res;
    }
}