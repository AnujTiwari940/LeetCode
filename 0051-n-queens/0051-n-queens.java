class Solution {
    List<List<String>> ans=new ArrayList<>();//global list
    public List<List<String>> solveNQueens(int n) {
        char board[][]=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        nQueens(0,board);
        return ans;
    }
    public void nQueens(int row,char board[][]){
        int n=board.length;
        if(row==n){//Base Case
            List<String> temp=new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }
        for(int col=0;col<n;col++){
            if(CanQueenBePlaced(row,col,board)){
                board[row][col]='Q';//mark
                nQueens(row+1,board);//move to next row
                board[row][col]='.';//unmark(backtracking)
            }
        }
    }
    public static boolean CanQueenBePlaced(int row,int col,char board[][]){
        //check column
        int i=row-1;
        while(i>=0){
            if(board[i][col]=='Q')return false;
            i--;
        }
        //left diagonal check
        i=row-1;
        int j=col-1;
        while(i>=0 && j>=0){
            if(board[i][j]=='Q')return false;
            i--;
            j--;
        }
        //right diagonal check
        i=row-1;
        j=col+1;
        while(i>=0 && j<board.length){
            if(board[i][j]=='Q')return false;
            i--;
            j++;
        }
        return true;
    }
}