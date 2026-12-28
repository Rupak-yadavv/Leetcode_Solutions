class Solution {
    public List<List<String>> solveNQueens(int n) {
     List<List<String>> ans = new ArrayList<>();
     List<String> list = new ArrayList<>();
     char board[][]= new char[n][n];
     for (int i =0;i<n ;i++){
        for (int j =0;j<n ;j++){
            board[i][j]='.';
        }
     }
     solve(0 , board , ans, n );
     return ans ;
    }
    static void  solve(int col ,char [][] board ,List<List<String>> ans , int n ){
      if(col ==n){
        List<String> list = new ArrayList<>();
        for (int i =0;i<n ;i++){
            list.add(new String(board[i]));
        }
        ans.add(list);
        return ;
      }
      for(int row =0; row <n ;row++){
         if(issafe( row , col , board, n )){
            board[row][col]='Q';
            solve(col+1 , board , ans , n );
            board[row][col]='.';
            }
        }
    }
    static boolean issafe(int row , int col , char [][] board ,int n ){
       int dubrow = row ;
       int dubcol = col ;
       while (row >=0 && col>=0){
        if(board[row][col]=='Q') return false ;
        row--;
        col--;
       }
       row = dubrow ;
       col = dubcol ;
       while(col>=0){
        if(board[row][col]=='Q')return false ;
        col--;
       }
       row = dubrow ;
       col = dubcol ;
       while(col>=0 && row <n){
        if(board[row][col]=='Q')return false ;
        col--;
        row++;
       }
        return true;
    }
}