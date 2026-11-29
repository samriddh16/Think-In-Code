import java.util.Arrays;

// If we try to solve this problem by tabulation approach, it will be very similar to fibonacci sequence
// problem and hence we can solve it with tabulation+constant space too.
public class DP4_ClimbingStairs_I {
    // Memoization Approach
    public static int getWays(int count, int n, int[] arr) {
        if(count>n) return 0;
        if(count==n) return 1;
        if(arr[count]!=-1) return arr[count];
        return arr[count] = getWays(count+1, n,arr)+getWays(count+2, n,arr);
    }
    public static void main(String[] args) {
        // Memoization Approach
//        int n=46;
//        int[] arr=new int[n+1];
//        Arrays.fill(arr,-1);
//        int result = getWays(0,n,arr);
//        System.out.println(result);

        // Tabulation Approach
//        int n=45;
//        if(n==0 || n==1 || n==2){
//            System.out.println(n);
//            return;
//        }
//        int[] arr=new int[n+1];
//        arr[0]=0;
//        arr[1]=1;
//        arr[2]=2;
//        for(int i=3;i<=n;i++){
//            arr[i]=arr[i-1]+arr[i-2];
//        }
//        System.out.println(arr[n]);

        // Tabulation Approach + Constant Space
        int n=45;
        if(n==0 || n==1 || n==2){
            System.out.println(n);
            return;
        }
        int a=1;
        int b=2;
        int c=0;
        for(int i=3;i<=n;i++){
            c=a+b;
            a=b;
            b=c;
        }
        System.out.println(c);
    }
}
