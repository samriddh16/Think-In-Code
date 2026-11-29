public class BTrack5_WordSearch {
    public static void searchWord(char[][] board, String word, int row, int col) {

    }
    public static void main(String[] args) {
        char[][] board = {
                {'A','B','C','E'},
                {'S','F','C','S'},
                {'A','D','E','E'}
        };
        String word = "ABCCED";
        for(int i=0 ; i<board.length ; i++) {
            for(int j=0 ; j<board[i].length ; j++) {
                if(board[i][j] == word.charAt(0)) {
                    board[i][j] = '$';
                    searchWord(board, word, i, j);
                    board[i][j] = word.charAt(0);
                }
            }
        }
    }
}
