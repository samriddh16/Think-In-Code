package Knapsack;
import java.util.Arrays;

public class Knp1_SubsetSum {
    public static void main(String[] args) {
        int[] arr = {3, 34, 4, 12, 5, 2};
        int sum = 30;
        int n = arr.length;
        int[][] dp = new int[n+1][sum+1];
//        for(int[] ar:dp)
//            Arrays.fill(ar,-1);
//        boolean res = solve(n, sum, arr, dp) != 0;
//        System.out.println(res);

        // Approach 2 - Bottom Up - We can also make it space optimized by taking a prev and curr array instead
        // of whole 2D array
        for(int i=0 ; i<sum+1 ; i++)
            dp[0][i] = 0;

        for(int i=0 ; i<n+1 ; i++)
            dp[i][0] = 1;

        for(int i=1; i<n+1 ; i++){
            for(int j=1 ; j<sum+1 ; j++){
                int skip = dp[i-1][j];
                int take=0;
                if(arr[i-1]<=j)
                    take = dp[i-1][j-arr[i-1]];
                dp[i][j] = take | skip;
            }
        }
        boolean res = dp[n][sum]!=0;
        System.out.println(res);
    }

    // Approach 1 - Recursive
//    public static int solve(int n, int sum, int[] arr, int[][] dp){
//        if(sum==0)
//            return 1;
//        if(n<=0)
//            return 0;
//        if(dp[n-1][sum]!=-1) return dp[n-1][sum];
//        int skip = solve(n-1, sum, arr, dp);
//        int take=0;
//        if(arr[n-1]<=sum)
//            take = solve(n-1, sum-arr[n-1], arr, dp);
//
//        return dp[n-1][sum] = skip | take;
//    }
}
