class Bank {
    long [] b;
    int n;
    public Bank(long[] balance) {
        b=new long[balance.length+1];
        n=balance.length;
        for(int i=0;i<balance.length;i++)b[i+1]=balance[i];
    }
    
    public boolean transfer(int account1, int account2, long money) {
        if(account1>n || account2>n || b[account1]-money<0)return false;
        b[account1]-=money;
        b[account2]+=money;
        return true;
    }
    
    public boolean deposit(int account, long money) {
        if(account>n)return false;
        b[account]+=money;
        return true;
    }
    
    public boolean withdraw(int account, long money) {
        if(account>n || b[account]-money<0)return false;
        b[account]-=money;
    
        return true;
    }
}

/**
 * Your Bank object will be instantiated and called as such:
 * Bank obj = new Bank(balance);
 * boolean param_1 = obj.transfer(account1,account2,money);
 * boolean param_2 = obj.deposit(account,money);
 * boolean param_3 = obj.withdraw(account,money);
 */