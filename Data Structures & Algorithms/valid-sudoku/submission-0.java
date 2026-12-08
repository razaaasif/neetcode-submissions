class Solution {
    public boolean isValidSudoku(char[][] board) {
        int len = board.length;
        //check each row conatins 1-9
        for(int i = 0; i < len; i++){
            boolean[] number = new boolean[len+1];
            for(int j = 0; j < len; j++){
                if(board[i][j] == '.') continue;
                if(number[board[i][j] - '0']){
                    return false;
                } else {
                    number[board[i][j] - '0'] = true;
                }
            }
        }

        //check each col conatins 1-9
        for(int j = 0; j < len; j++){
            boolean[] number = new boolean[len+1];
            for(int i = 0; i < len; i++){
                if(board[i][j] == '.') continue;
                if(number[board[i][j] - '0']){
                    return false;
                } else {
                    number[board[i][j] - '0'] = true;
                }
            }
        }

        for(int i = 0; i < len; i = i + 3){
            for(int j = 0; j < len; j = j + 3){
                boolean[] number = new boolean[len+1];
                for(int row = i; row < i + 3; row++){
                    for(int col = j; col < j + 3 ; col++){
                        if(board[row][col] == '.') continue;
                        if(number[board[row][col] - '0']){
                            return false;
                        } else {
                            number[board[row][col] - '0'] = true;
                        }        
                    }
                }
            }
        }



        return true;
    }
    private boolean isValidRow(int row, int col, int len, char[][] board){
        for(int i = row; i < i + 3; i++){
            boolean[] number = new boolean[len+1];
            for(int j = 0; j < len; j++){
                if(board[i][j] == '.') continue;
                if(number[board[i][j] - '0']){
                    return false;
                } else {
                    number[board[i][j] - '0'] = true;
                }
            }
        }   
        return true;      
    }

    private boolean isValidCol(int row, int col, int len, char[][] board){
        for(int j = col; j < col+3; j++){
            boolean[] number = new boolean[len+1];
            for(int i = 0; i < len; i++){
                if(board[i][j] == '.') continue;
                if(number[board[i][j] - '0']){
                    return false;
                } else {
                    number[board[i][j] - '0'] = true;
                }
            }
        }
        return true;      
    }

    private boolean isValid3x3(int row, int col, int len, char[][] board){
        boolean[] number = new boolean[len+1];
        for(int i = row; i < row+3; i++ ){
            for(int j = col; j < col+3; j++){
                if(board[i][j] == '.') continue;
                if(number[board[i][j] - '0']){
                    return false;
                } else {
                    number[board[i][j] - '0'] = true;
                }
            }
        }
        return true;
    }
}
