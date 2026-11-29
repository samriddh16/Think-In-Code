public class DP1_FibonacciSequence {
    // Memoization Approach (DP)
    public static int fib(int n, int[] arr) {
        if(arr[n]!=0) return arr[n];
        if(n==0 || n==1) {
            arr[n]=n;
            return n;
        }
        int val =  fib(n-1, arr) + fib(n-2, arr);
        arr[n]=val;
        return val;
    }
    public static void main(String[] args) {
        int n=9;
//        int[] arr=new int[n+1];
//        int result = fib(n,arr);
//        System.out.println(result);

        // Tabulation Approach (DP) with constant space
        int a=0,b=1;
        if(n==0){
            System.out.println(0);
            return;
        }else if (n==1){
            System.out.println(1);
            return;
        }
        int c=0;
        for(int i=0 ; i<=n-2 ; i++){
            c=a+b;
            a=b;
            b=c;
        }
        System.out.println(c);
    }
}
