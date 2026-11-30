class Cashier {
    Map<Integer,Integer> map;
    int i;
    int n;
    int discount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        map=new HashMap<>();
        i=0;
        this.n=n;
        this.discount=discount;
        for(int i=0;i<products.length;i++)map.put(products[i],prices[i]);
    }
    
    public double getBill(int[] product, int[] amount) {
        double res=0;
        for(int i=0;i<product.length;i++){
            res+=map.get(product[i])*amount[i];
        }
        i++;
        if(i==n) {
            i=0;
            return res*(100-discount)/100;}
        return res;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */