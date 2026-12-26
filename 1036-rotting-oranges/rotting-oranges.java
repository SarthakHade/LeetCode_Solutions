class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int time = 0;
        int freshcount = 0;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        Queue<int[]> q = new LinkedList<>();
        

        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                if(grid[i][j] == 2) q.offer(new int[] {i,j});
                else if(grid[i][j] == 1) freshcount++;
            }
        }
        if(freshcount == 0) return 0;

        while(!q.isEmpty() && freshcount>0){
            time++;
            int size = q.size();

            for(int i = 0;i<size;i++){
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];

                for(int[] dir : directions){
                    int nr = r + dir[0];
                    int nc = c + dir[1];

                    if(nr>=0 && nr<rows && nc>=0 && nc<cols && grid[nr][nc]==1){
                        grid[nr][nc]=2;
                        freshcount--;
                        q.offer(new int[]{nr,nc});
                    }
                }
            }
        }
        return freshcount == 0 ? time : -1;

        
    }
}