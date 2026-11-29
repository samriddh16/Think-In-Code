import java.util.Arrays;

public class DA3_IncrementSubmatricesByOne {
    public static void main(String[] args) {
        int n = 3;
        int[][] queries = {
                {1, 1, 2, 2},
                {0, 0, 1, 1}
        };
        int[][] res = new int[n][n];
        for(int[] arr:queries){
            int row1=arr[0],col1=arr[1],row2=arr[2],col2=arr[3];
            for(int i=row1 ; i<=row2 ; i++){
                res[i][col1]+=1;
                if(col2+1<n){
                    res[i][col2+1]+=-1;
                }
            }
        }
        for(int i=0 ; i<n ; i++){
            for(int j=1 ; j<n ; j++){
                res[i][j]+=res[i][j-1];
            }
        }
        System.out.println(Arrays.deepToString(res));
    }
}
