package Knapsack;
import java.util.Arrays;

// Remember one thing, this count subsets type of problem where in the array, 0 can also be there, we can't simply
// return when sum==0, because it can miss the cases where we could have included 0, as adding or subtracting 0
// does not affect the sum. So we have to consider all the elements that is, when we reach n==0 then we check whether
// sum==0 or not.

public class Knp3_CountSubsetsWithSum {
    public static void main(String[] args) {
        int[] arr = {28, 4, 3, 27, 0, 24, 26};
        int target = 24;
        int n = arr.length;
        int[][] dp = new int[n+1][target+1];
//        for(int[] ar: dp)
//            Arrays.fill(ar,-1);
//        int res = solve(n,target,arr,dp);
//        System.out.println(res);

        //  Approach-2 Bottom Up - can be made space optimized
        dp[0][0]=1;

        for(int i=1 ; i<=n ; i++){
            for(int j=0 ; j<=target ; j++){
                int skip = dp[i-1][j];
                int take=0;
                if(arr[i-1] <=j)
                    take = dp[i-1][j-arr[i-1]];
                dp[i][j] = skip + take;
            }
        }
        int res = dp[n][target];
        System.out.println(res);
    }

    // Approach 1 - Recursive
//    public static int solve(int n, int sum , int[] arr, int[][] dp){
//        if (n == 0)
//            return sum == 0 ? 1 : 0;
//        if(n<=0)
//            return 0;
//        if(dp[n][sum]!=-1)  return dp[n][sum];
//        int skip = solve(n-1, sum, arr, dp);
//        int take=0;
//        if(arr[n-1]<=sum)
//            take = solve(n-1,sum-arr[n-1],arr,dp);
//        return dp[n][sum]=take+skip;
//    }
}
