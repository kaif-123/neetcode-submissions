class Solution {
    static boolean check(char [][]board,int i,int j,char ch){
        //rows mai element h?
        for(int k=0;k<9;k++){
            if(board[i][k]==ch) return false;
        }
        //colums mai element h?
        for(int k=0;k<9;k++){
            if(board[k][j]==ch) return false;
        }
        //fir chhota wla box mai check kro
        int nRow=i/3*3;
        int nCol=j/3*3;
        for(int a=nRow;a<nRow+3;a++){
            for(int b=nCol;b<nCol+3;b++){
                if(board[a][b]==ch) return false;
            }
        }
        return true;
    }
    static boolean helper (char [][]board){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.') continue;
                char ch=board[i][j];
                board[i][j]='.';
                if(check(board,i,j,ch)==false) return false;
                board[i][j]=ch;
            }
        }
        return true;
    }
    public boolean isValidSudoku(char[][] board) {
        return helper(board);
    }
}
