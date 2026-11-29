import java.util.Arrays;
import java.util.Comparator;

// This problem is very similar to Longest Increasing Subsequence, but we cannot directly apply LIS here since
// it never changes the order of elements, but in this ques it may happen that after changing the order we get
// a longer sequence so we are sorting before applying LIC here because sorting will give the best order
public class DP5_MaxLengthOfPairChain {
    public static void main(String[] args) {

          // Memoization Approach
//        int[][] pairs = {{1, 2},{7, 8},{4,5}};
//        int n = pairs.length;
//        Arrays.sort(pairs, (a,b)-> Integer.compare(a[0],b[0]));
//        int[][] dp = new int[n][n];
//        int res = lis(pairs,-1,0,dp);
//        System.out.println(res);

        // Tabulation Approach
        int[][] pairs = {{1, 2},{7, 8},{4,5}};
        int n = pairs.length;
        Arrays.sort(pairs, Comparator.comparingInt(a -> a[0]));
        int[] memo = new int[n];
        int maxLength = 1;
        Arrays.fill(memo, 1);
        for(int i=0; i<n; i++){
            for(int j=0 ; j<i; j++){
                if(pairs[j][1]<pairs[i][0]){
                    memo[i]=Math.max(memo[i],memo[j]+1);
                    maxLength=Math.max(maxLength,memo[i]);
                }
            }
        }
        System.out.println(maxLength);
    }

    // Memoization Approach
    public static int lis(int[][] pairs, int prevIdx, int idx, int[][] dp) {
        if(idx >= pairs.length) return 0;
        if(prevIdx!=-1 && dp[prevIdx][idx] != 0) return dp[prevIdx][idx];
        int skip = lis(pairs, prevIdx , idx+1 , dp);
        int take=0;
        if(prevIdx==-1 || pairs[idx][0]>pairs[prevIdx][1]){
            take = 1+lis(pairs, idx , idx+1 , dp);
        }
        if(prevIdx!=-1)
            return dp[prevIdx][idx]=Math.max(take, skip);
        return Math.max(take, skip);
    }
}
