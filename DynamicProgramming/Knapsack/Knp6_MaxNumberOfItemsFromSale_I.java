package Knapsack;
import java.util.Arrays;

public class Knp6_MaxNumberOfItemsFromSale_I {
    public static void main(String[] args) {
        int[][] items = {
                {2, 4},
                {3, 2},
                {4, 1},
                {6, 4},
                {12, 4}
        };

        int budget = 8;
        int n = items.length;
        int[] copyArr = new int[n];
        int minPrice = Integer.MAX_VALUE;
        for(int i=0 ; i<n ; i++){
            int copies = 0;
            minPrice = Math.min(minPrice, items[i][1]);
            for(int j=0 ; j<n ; j++){
                if(i==j) continue;
                if(items[j][0]%items[i][0]==0)
                    copies++;
            }
            copyArr[i] = copies;
        }
        int[][] dp = new int[n+1][budget+1];
//        for(int[] arr:dp)
//            Arrays.fill(arr, -1);
//        int res = solve(n,budget,minPrice,items,copyArr,dp);
//        System.out.println(res);

        // Bottom Up
        for(int i=0 ; i<budget+1 ; i++){
            dp[0][i] = i/minPrice;
        }
        for(int i=1 ; i<n+1 ; i++){
            for(int j=0 ; j<budget+1 ; j++){
                int skip = dp[i-1][j];
                int take=0;
                if(items[i-1][1]<=j)
                    take = 1+copyArr[i-1]+dp[i-1][j-items[i-1][1]];
                dp[i][j] = Math.max(take, skip);
            }
        }
        System.out.println(dp[n][budget]);
    }

    // Recursive Approach
//    public static int solve(int n, int budget, int minPrice, int[][] items, int[] copies, int[][] dp ) {
//        if(n==0)
//            return budget/minPrice;
//        if(dp[n][budget]!=-1) return dp[n][budget];
//        int skip = solve(n-1, budget, minPrice, items, copies, dp);
//        int take=0;
//        if(items[n-1][1]<=budget)
//            take = 1+copies[n-1]+solve(n-1, budget-items[n-1][1], minPrice, items, copies, dp);
//        return dp[n][budget] = Math.max(take, skip);
//    }
}
