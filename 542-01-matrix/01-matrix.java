class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[][] dist = new int[rows][cols];
        boolean[][] visited = new boolean[rows][cols];
        Queue<int[]> q = new LinkedList<>();
         int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                if(mat[i][j]==0){
                    q.add(new int[] {i,j,0});
                    visited[i][j] = true;
                }
            }
        }

        while(!q.isEmpty()){
            int[] cell = q.poll();
            int r = cell[0];
            int c = cell[1];
            int steps = cell[2];

            dist[r][c] = steps;

            for(int[] dir : directions){
                int nr = r + dir[0];
                int nc = c + dir[1];

                if(nr>=0 && nr<rows && nc>=0 && nc<cols && !visited[nr][nc]){
                    visited[nr][nc] = true;
                    q.add(new int[] {nr,nc,steps+1});
                } 
            }
        }
        return dist;
        
    }
}