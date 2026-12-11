import java.util.Arrays;

public class DP8_PathsInMatrixWhoseSumIsDivByK {
    static final int MOD = 1000000007;
    // Memoization Approach
    public static int findPathSum(int[][] matrix, int k, int i, int j, int[][][] store, int sum) {
        int m = matrix.length, n = matrix[0].length;
        if(i==m-1 && j==n-1){
            sum = (sum + matrix[i][j]) % k;
            return (sum == 0) ? 1 : 0;
        };
        if(i>=m || j>=n) return 0;
        if(store[i][j][sum]!=-1) return store[i][j][sum];
        int path1 = findPathSum(matrix, k, i+1,j,store,(sum+matrix[i][j])%k);
        int path2 = findPathSum(matrix, k, i, j+1,store,(sum+matrix[i][j])%k);
        return store[i][j][sum] = (path1+path2)%MOD;
    }
    public static void main(String[] args) {
        int[][] grid = {
                {1},
                {2},
                {3},
                {4}
        };
        int k = 2;

        int m=grid.length, n=grid[0].length;
        int[][][] store = new int[m][n][k];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                Arrays.fill(store[i][j], -1);
            }
        }
        int result =  findPathSum(grid,k,0,0,store,0);
        System.out.println(result);
    }
}
