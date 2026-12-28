class Solution {
    public int numEnclaves(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int[][] visited = new int[rows][cols];
        int[][] dir = {{-1,0},{1,0},{0,-1},{0,1}};
        
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                if(i == 0 || i == rows-1 || j==0 || j== cols-1){
                    if(grid[i][j]==1) {
                        q.add(new int[] {i,j});
                        visited[i][j] = 1;
                    }
                }
            }
        }

        while(!q.isEmpty()){
            int[] cell = q.poll();
            int row = cell[0];
            int col = cell[1];

            for(int i = 0;i<4;i++){
                int nr = row + dir[i][0];
                int nc = col + dir[i][1];

                if(nr>=0 && nr<rows && nc>=0 && nc<cols && grid[nr][nc] == 1 && visited[nr][nc] == 0){
                    q.add(new int[] {nr,nc});
                    visited[nr][nc] = 1;
                }
            }
        }
        int count = 0;
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                if(grid[i][j] == 1 && visited[i][j]==0) count++;
            }
        }
        return count;

    }
}