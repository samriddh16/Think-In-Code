import java.util.ArrayList;
import java.util.List;

public class BTrack3_NQueens_I {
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
    public static void solveNQueens(char[][] board, int n, int i, List<List<String>> lists) {
        if(i==n){
            printBoard(board,lists);
            return;
        }
        for(int j=0 ; j<n ; j++){
            if(isValid(board, n,i,j)){
                board[i][j] = 'Q';
                solveNQueens(board, n, i+1, lists);
                board[i][j] = '.';
            }
        }
    }
    public static void printBoard(char[][] board, List<List<String>> lists){
        List<String> list = new ArrayList<>();
        for(int i=0 ; i<board.length ; i++){
            StringBuilder sb = new StringBuilder();
            for(int j=0 ; j<board.length ; j++){
                sb.append(board[i][j]);
            }
            list.add(sb.toString());
        }
        lists.add(list);
    }
    public static void main(String[] args) {
        int n=15;
        char[][] board=new char[n][n];
        List<List<String>> result = new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        solveNQueens(board,n,0, result);
        System.out.println(result);
    }
}
