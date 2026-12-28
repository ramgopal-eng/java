class Solution {
    public void solveSudoku(char[][] board) {
     solve(board,0,0);
    
     

    }
    static boolean solve(char[][]board,int row,int col){
        if(col==9){
            row++;
            col=0;
        }
        if(row==9){
          return true;
        }
        if(board[row][col]!='.'){
            return solve(board,row,col+1);
        }
        else{
            for(char val='1';val<='9';val++){
                if(isitsafe(board,row,col,val)==true){
                    board[row][col]=val;
                    boolean ans=solve(board,row,col+1);
                    if(ans==true){
                        return true;
                    }
                    board[row][col]='.';
                }
            }
        }
        return false;
    }
    static boolean isitsafe(char[][]board,int row,int col,int val){
        //col
        for(int i=0;i<board[0].length;i++){
            if(board[row][i]==val){
                return false;
            }
        }
    
    // row
       for(int i=0;i<board.length;i++){
        if(board[i][col]==val){
            return false;
        }
       }
       //3 x 3 matrix
       int sr =row-row%3;
       int sc=col-col%3;
       for(int i=sr;i<sr+3;i++){
        for(int j=sc;j<sc+3;j++){
            if(board[i][j]==val){
                return false;
            }
        }
       }
         return true;
}
}