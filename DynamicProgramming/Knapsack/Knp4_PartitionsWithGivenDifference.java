package Knapsack;
import java.util.Arrays;

// Remember one thing, when we write recursive code and try to convert it to bottom up one then we first try to
// populate the dp array according to the base cases, then we convert the recursive calls to table lookup and then
// for the result we look at the initial state in recursive code. For example if initially we have passed solve(n,0)
// then for the result in bottom up we have to take this index only that is dp[n][0].

public class Knp4_PartitionsWithGivenDifference {
    public static void main(String[] args) {
        int[] arr = {1,1,2,2};
        int diff = 0;
        int n = arr.length;
        int total=0;
        for(int e:arr)
            total+=e;
        int[][] dp = new int[n+1][301];

//        for(int[] ar:dp)
//            Arrays.fill(ar,-1);
//        int res = solve(n,0,diff,total, arr,dp);
//        System.out.println(res);

        for(int i=0 ; i<301 ; i++){
            if(i+diff==total-i)
                dp[0][i]=1;
        }
        for(int i=1 ; i<=n ; i++){
            for(int j=0 ; j<301 ; j++){
                int skip = dp[i-1][j];
                int take=0;
                if(j+arr[i-1]<=300)
                    take = dp[i-1][j+arr[i-1]];
                dp[i][j] = skip+take;
            }
        }
        int res = dp[n][0];
        System.out.println(res);
    }

    // Recursive Approach
//    public static int solve(int n, int sum, int diff,int total, int[] arr, int[][] dp ){
//        if(n==0){
//            if(sum+diff==total-sum)
//                return 1;
//            return 0;
//        }
//        if(dp[n][sum]!=-1) return dp[n][sum];
//        int skip = solve(n-1, sum,diff, total, arr, dp);
//        int take = solve(n-1, sum+arr[n-1], diff, total, arr, dp);
//        return dp[n][sum] = skip+take;
//    }
}
