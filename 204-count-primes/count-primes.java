class Solution {
    public int countPrimes(int n) {
        if(n<=2){
            return 0;
        }
        return countprime(n);
    }
     static int countprime(int n) {
        if(n==0 || n==1){
            return 0;
        }
        int prime[]=new int[n];
        prime[0]=1;
        prime[1]=1;
        for(int i=2;i*i<=n;i++){
            if(prime[i]==0){
                for(int j=2;i*j<n;j++){
                    prime[i*j]=1;
                }
            }
        }
       int c=0;
        for(int i=2;i<n;i++){
            if(prime[i]==0) c++;
        }
        return c;
    }
}