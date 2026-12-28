class Solution {
    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        int[][] visited = new int[rows][cols];
        int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};

        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                boolean isBorder = (i==0 || i == rows-1 || j==0 || j == cols-1);
                if(board[i][j] == 'O' && isBorder &&visited[i][j]==0){
                    dfs(i,j,visited,board,directions);
                }
            }
        }
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                if(board[i][j] == 'O' && visited[i][j]==0){
                    board[i][j] = 'X';
                }
            }
        }
    }
    public void dfs(int row,int col,int[][] visited,char[][] board,int[][] directions){
        int rows = board.length;
        int cols = board[0].length;
        visited[row][col] = 1;
        for(int i = 0;i<4;i++){
            int nr = row + directions[i][0];
            int nc = col + directions[i][1];

            if(nr>=0 && nr<rows && nc>=0 && nc<cols && visited[nr][nc]==0 && board[nr][nc] == 'O') {
                dfs(nr,nc,visited,board,directions);
            }
        }

    }
}