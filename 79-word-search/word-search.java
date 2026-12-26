class Solution {
    public boolean exist(char[][] board, String word) {
     for(int i=0;i<board.length;i++){
        for(int j=0;j<board[0].length;j++){
            if(isBoard(board,word,0,i,j)){
                return true;
            }
        }
        
     }  
     return false; 
    }
    private boolean isBoard(char[][] board,String word,int index,int row,int col){
        if(index==word.length()){
            return true;
        }
     
         if(row<0 || col<0 || row>=board.length|| col>=board[0].length){
            return false;
         }
             if(board[row][col]!=word.charAt(index)){
                            return false;
              }
                                      
             
         char temp = board[row][col];
         board[row][col]='#';
         boolean found = 
             isBoard(board,word,index+1,row-1,col)||
             isBoard(board,word,index+1,row+1,col) || 
             isBoard(board,word,index+1,row,col-1) || 
             isBoard(board,word,index+1,row,col+1);
             board[row][col]=temp;
             return found;
    }
}