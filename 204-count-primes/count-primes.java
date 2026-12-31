class Solution {
    // public boolean isPrime(int n){
    //     if(n<2) return false;
    //     if(n==2) return true;
    //     if(n%2==0) return false;
    //     for(int i=3; i<=n/i; i+=2){
    //         if(n%i==0) return false;
    //     }
    //     return true;
    // }
    public int countPrimes(int n) {
        // int count = 0;
        // for(int i=0; i<n; i++){
        //     if(isPrime(i)) count++;
        // }
        // return count;
        if(n<=1) return 0;
        
        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);

        int i=2;
        while(i*i<=n){
            if(isPrime[i]==true){
                for(int j=i*i; j<n; j+=i){ 
                    isPrime[j] = false;
                }
            }
            i++;
        }

        int count=0;
        for(int k=2; k<n; k++){
            if(isPrime[k] == true) count++;
        }
        return count;
    }
}