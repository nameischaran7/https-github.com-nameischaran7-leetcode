class ProductOfNumbers {
    int[] pre;
    int i;
    public ProductOfNumbers() {
        i=1;
        pre=new int[4000002];
        Arrays.fill(pre,1);
    }
    
    public void add(int num) {
        if(num!=0){
        pre[i]=pre[i-1]*num;}
        else {
            int j=i-1;
            while(j>=0)pre[j--]=0;
            pre[i]=1;
        }
        i++;
    }
    
    public int getProduct(int k) {
        if(pre[i-k-1]==0)return 0;
        return pre[i-1]/pre[i-k-1];
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */