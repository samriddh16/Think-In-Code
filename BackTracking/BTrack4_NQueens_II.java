import java.util.ArrayList;
import java.util.List;

public class BTrack4_NQueens_II {
    static int count = 0;
    public static boolean isValid(char[][] board, int n, int row, int col){
        int l = row-1, m = col+1;
        for(int i=row-1 ; i>=0 ; i--){
            if(board[i][col]=='Q')
                return false;
        }
        while(l>=0&&m<n){
            if(board[l][m]=='Q')
                return false;
            l--;
            m++;
        }
        l=row-1; m=col-1;
        while(l>=0&&m>=0){
            if(board[l][m]=='Q')
                return false;
            l--;
            m--;
        }
        return true;
    }
    public static void solveNQueens(char[][] board, int n, int i) {
        if(i==n){
            count++;
            return;
        }
        for(int j=0 ; j<n ; j++){
            if(isValid(board, n,i,j)){
                board[i][j] = 'Q';
                solveNQueens(board, n, i+1);
                board[i][j] = '.';
            }
        }
    }

    public static void main(String[] args) {
        int n=1;
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        solveNQueens(board,n,0);
        System.out.println(count);
    }
}
