class Solution {
    int directions[][]={{0,1},{0,-1},{-1,0},{1,0}};
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int r=grid.length,c=grid[0].length;
        boolean visited[][]=new boolean[r][c];
        int islands=0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(!visited[i][j] && grid[i][j]=='1'){
                    islands++;
                    dfs(i,j,grid,visited);
                }
            }
        }
        return islands;
        
    }
    void dfs(int r,int c, char grid[][], boolean visited[][]){
        if(r<0 || c>=grid[0].length || r>=grid.length || c<0 || visited[r][c] || grid[r][c]=='0')  return;
        visited[r][c]=true;
        for(int dir[]:directions){
            dfs(r+dir[0],c+dir[1],grid,visited);
        }
    }
}