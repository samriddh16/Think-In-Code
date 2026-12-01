// Time Complexity - O(n*log(log(n)))

import java.util.Arrays;

public class MB0_Concept_SieveOfEratosthenes {
    public static void main(String[] args) {
        int n=31,count=0;
        int[] isPrime = new int[n+1];
        Arrays.fill(isPrime,1);
        isPrime[0]=0;
        isPrime[1]=0;
        for (int i=2; i*i<=n; i++) {
            if (isPrime[i]==1) {
                for(int j=2 ; i*j<=n ; j++){
                    isPrime[i*j]=0;
                }
            }
        }
        for(int e:isPrime){
            if(e==1)
                count++;
        }
        System.out.println(count);
    }
}
