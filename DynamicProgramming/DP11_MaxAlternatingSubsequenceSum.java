public class DP11_MaxAlternatingSubsequenceSum {
    public static void main(String[] args) {

        // Memoization Approach
//        int[] nums = {6,2,1,2,4,5};
//        int n = nums.length;
//        long[][] memo = new long[n+1][2];
//        long result = solve(nums,0,1,memo);
//        System.out.println(result);

        // Tabulation Approach - 1 based indexing
        int[] nums = {6,2,1,2,4,5};
        int n = nums.length;
        long[][] memo = new long[n+1][2];
        for(int i=1 ; i<=n ; i++){
            memo[i][0] = Math.max(memo[i-1][1]-nums[i-1],memo[i-1][0]);
            memo[i][1] = Math.max(memo[i-1][0]+nums[i-1],memo[i-1][1]);
        }
        System.out.println(Math.max(memo[n][0],memo[n][1]));
    }

    // Memoization Approach
    public static long solve(int[] nums, int idx, int flag, long[][] memo) {
        if(idx>=nums.length) return 0;
        if(memo[idx][flag]!=0) return memo[idx][flag];
        long skip = solve(nums,idx+1,flag,memo);
        int val = nums[idx];
        if(flag==0) {
            val = -val;
        }
        long take = val+solve(nums,idx+1,flag^1,memo);
        return memo[idx][flag] =  Math.max(take,skip);
    }
}
