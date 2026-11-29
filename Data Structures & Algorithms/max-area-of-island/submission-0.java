class Solution {
    int directions[][]={{1,0},{0,1},{-1,0},{0,-1}};
    public int maxAreaOfIsland(int[][] grid) {
        if(grid==null || grid.length==0) return 0;
        int r=grid.length,c=grid[0].length;
        boolean visited[][]=new boolean[r][c];
        int maxArea=0;
        int count[]=new int[1];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(!visited[i][j] && grid[i][j]==1){
                    dfs(i,j,grid,visited,count);
                    maxArea=Math.max(maxArea,count[0]);
                    count[0]=0;
                }
            }
        }
        return maxArea;
        
    }
    void dfs(int r,int c,int grid[][],boolean visited[][],int count[]){
        if(r<0 || r>=grid.length || c<0 || c>=grid[0].length || visited[r][c] || grid[r][c]==0) return;
        visited[r][c]=true;
        count[0]++;
        for(int dir[]:directions){
            dfs(r+dir[0],c+dir[1],grid,visited,count);
        }
    }
}
