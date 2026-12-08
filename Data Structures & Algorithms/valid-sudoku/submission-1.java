class Solution {
    public boolean isValidSudoku(char[][] board) {
        int len = board.length;

        boolean[][] seenInCol = new boolean[len][len+1];
        boolean[][] seenInRow = new boolean[len][len+1];
        boolean[][][] seenInSquare = new boolean [3][3][len+1];
        for(int i = 0; i < len; i++){
            for(int j = 0; j < len; j++){
                if(board[i][j] == '.') continue;
                    int num = board[i][j] - '0';
                    if(seenInRow[i][num] || seenInCol[j][num] || seenInSquare[i/3][j/3][num]){
                        return false;
                    } else {
                        seenInRow[i][num] = true;
                        seenInCol[j][num] = true;
                        seenInSquare[i/3][j/3][num] = true;
                }        
            }
        }
        return true;
    }
}
