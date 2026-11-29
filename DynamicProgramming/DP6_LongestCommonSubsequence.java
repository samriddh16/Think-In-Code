import java.util.Arrays;

// Here printing of LCS is also done
public class DP6_LongestCommonSubsequence {
    public static void main(String[] args) {
        // Memoization Approach
//        String text1 = "abcbdab";
//        String text2 = "bdcaba";
//        int m = text1.length();
//        int n = text2.length();
//        int[][] LCS = new int[m + 1][n + 1];
//        for(int[] array1D: LCS){
//            Arrays.fill(array1D, -1);
//        }
//        int result = lcs(text1,text2,0,0,LCS);
//        System.out.println(result);

        // Bottom Up Approach
        String text1 = "abcbdab";
        String text2 = "bdcaba";
        int m = text1.length();
        int n = text2.length();
        int[][] LCS = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) {
            LCS[i][0] = 0;
        }
        for (int j = 0; j <= n; j++) {
            LCS[0][j] = 0;
        }
        for(int i=1 ; i<=m ; i++){
            for(int j=1 ; j<=n ; j++){
                if(text1.charAt(i-1)==text2.charAt(j-1)){
                    LCS[i][j]=LCS[i-1][j-1]+1;
                }else{
                    LCS[i][j] = Math.max(LCS[i-1][j], LCS[i][j-1]);
                }
            }
        }
        System.out.println(LCS[m][n]);
        printLCS(text1, text2, LCS);
    }

    public static void printLCS(String text1, String text2, int[][] LCS){
        int m = text1.length();
        int n = text2.length();
        StringBuilder sb = new StringBuilder();
        while(m>0 && n>0){
            if(text1.charAt(m-1)==text2.charAt(n-1)){
                sb.append(text1.charAt(m-1));
                m--;
                n--;
            }else{
                if(LCS[m-1][n]>LCS[m][n-1])
                    m--;
                else
                    n--;
            }
        }
        sb.reverse();
        System.out.println(sb.toString());
    }

    // Memoization Approach
    public static int lcs(String text1, String text2, int i, int j, int[][] dp) {
        if(i == text1.length() || j == text2.length())
            return 0;
        if(dp[i][j] != -1) return dp[i][j];
        if(text1.charAt(i) == text2.charAt(j))
            return dp[i][j] = 1+lcs(text1, text2, i + 1, j + 1,dp);
        return dp[i][j] = Math.max(lcs(text1, text2, i + 1, j,dp), lcs(text1, text2, i, j + 1,dp));
    }
}
