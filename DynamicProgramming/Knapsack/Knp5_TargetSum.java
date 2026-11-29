package Knapsack;

import java.util.Arrays;

public class Knp5_TargetSum {
    public static void main(String[] args) {
        int[] nums = {1,2,3};
        int target = 0;
        int n = nums.length;
        int[][] dp = new int[n+1][2001];
//        for(int[] arr:dp)
//            Arrays.fill(arr, -1);
//        int res = solve(n,0,target, nums,dp);
//        System.out.println(res);

//        for(int i=0 ; i<2001 ; i++){
//            if(i == target+1000)
//                dp[0][i] = 1;
//        }
//        for(int i=1 ; i<n ; i++){
//            for(int j=0 ; j<2001 ; j++){
//
//            }
//        }
    }

    // Recursive Approach
    public static int solve(int n, int sum, int target, int[] nums, int[][] dp) {
        if(n==0){
            if(sum==target)
                return 1;
            return 0;
        }
        int nsum = sum+1000;
        if(dp[n][nsum]!=-1) return dp[n][nsum];
        int positive = solve(n-1,sum+nums[n-1],target,nums,dp);
        int negative = solve(n-1, sum-nums[n-1], target, nums, dp);
        return dp[n][nsum]=positive+negative;
        }
}
