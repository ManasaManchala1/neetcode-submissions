class Solution {
    int directions[][]={{0,1},{0,-1},{-1,0},{1,0}};
    public void solve(char[][] board) {
        int rows=board.length,cols=board[0].length;
        boolean visited[][]=new boolean[rows][cols];
        for(int i=0;i<rows;i++){
            if(board[i][0]=='O') dfs(i,0,board,visited);
            if(board[i][cols-1]=='O') dfs(i,cols-1,board,visited);
        }
        for(int j=0;j<cols;j++){
            if(board[0][j]=='O') dfs(0,j,board,visited);
            if(board[rows-1][j]=='O') dfs(rows-1,j,board,visited);
        }
        for(int i=1;i<rows-1;i++){
            for(int j=1;j<cols-1;j++){
                if(board[i][j]=='O' && !visited[i][j]) board[i][j]='X';
            }
        }
        
    }
    void dfs(int i,int j, char[][] board, boolean[][] visited){
        visited[i][j]=true;
        for(int dir[]:directions){
            int nr=i+dir[0];
            int nc=j+dir[1];
            if(nr<0 || nr>=board.length || nc<0 || nc>=board[0].length || visited[nr][nc]) continue;
            if(!visited[nr][nc] && board[nr][nc]=='O') dfs(nr,nc,board,visited);
        }
        
    }
}
