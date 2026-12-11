import javax.swing.*;
import java.util.Arrays;

public class DP10_ClimbingStairs_II {
    public static void main(String[] args) {
        // Memoization Approach
//        int n = 4;
//        int[] costs = {1,2,3,4};
//        int[] dp = new int[n+1];
//        Arrays.fill(dp,-1);
//        int result = solve(n,costs,dp);
//        System.out.println(result);

        // Tabulation Approach
//        int n = 4;
//        int[] costs = {1,2,3,4};
//        int[] dp = new int[n+1];
//        dp[0] = 0;
//        dp[1] = costs[0]+1;
//        if(n==0 || n==1){
//            System.out.println(dp[n]);
//        }
//        dp[2] = Math.min((dp[1]+costs[1]+1),costs[1]+4);
//
//        for(int i=3;i<=n;i++){
//            int cost1 = costs[i-1]+1+dp[i-1];
//            int cost2 = costs[i-1]+4+dp[i-2];
//            int cost3 = costs[i-1]+9+dp[i-3];
//            dp[i] = Math.min(Math.min(cost1,cost2),cost3);
//        }
//        System.out.println(dp[n]);

        // Tabulation + Constant Space
        int n = 4;
        int[] costs = {1,2,3,4};
        int first = 0;
        int second = costs[0]+1;
        if(n==1)
            System.out.println(second);
        int third = Math.min((second+costs[1]+1),costs[1]+4);
        int fourth=0;
        for(int i=3;i<=n;i++){
            int cost1 = costs[i-1]+1+third;
            int cost2 = costs[i-1]+4+second;
            int cost3 = costs[i-1]+9+first;
            fourth = Math.min(Math.min(cost1,cost2),cost3);
            first = second;
            second = third;
            third = fourth;
        }
        System.out.println(fourth);
    }

    // Memoization Approach
    public static int solve(int idx , int[] costs, int[] dp){
        if(idx<=0)
            return 0;
        if(dp[idx]!=-1) return dp[idx];
        int minCost = Integer.MAX_VALUE;
        for(int i=1 ; i<=3 ; i++){
            int cost = solve(idx-i,costs,dp)+costs[idx-1]+i*i;
            minCost = Math.min(minCost,cost);
        }
        return dp[idx]=minCost;
    }
}
