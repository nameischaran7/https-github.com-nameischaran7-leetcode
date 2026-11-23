class ProductOfNumbers {
    int[] pre;
    int i;
    int z=Integer.MIN_VALUE;
    public ProductOfNumbers() {
        i=1;
        pre=new int[4000002];
        Arrays.fill(pre,1);
    }
    
    public void add(int num) {
        if(num!=0){
        pre[i]=pre[i-1]*num;}
        else {
            z=i;
            pre[i]=1;
        }
        i++;
    }
    
    public int getProduct(int k) {
        if(z>=i-k)return 0;
        return pre[i-1]/pre[i-k-1];
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */