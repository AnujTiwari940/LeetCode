class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean visited[][] = new boolean[m][n];
        int count = 0;
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == '1' && !visited[i][j]) {
                    bfs(i, j, grid, visited);
                    count++;
                }
            }
        }
        return count;
    }
    void bfs(int i, int j, char[][] grid, boolean[][] visited) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();
        q1.add(i);
        q2.add(j);
        visited[i][j] = true;
        while(!q1.isEmpty()) {
            int row = q1.poll();
            int col = q2.poll();
            // UP
            if(row-1 >= 0 && grid[row-1][col] == '1' && !visited[row-1][col]) {
                q1.add(row-1);
                q2.add(col);
                visited[row-1][col] = true;
            }
            // DOWN
            if(row+1 < m && grid[row+1][col] == '1' && !visited[row+1][col]) {
                q1.add(row+1);
                q2.add(col);
                visited[row+1][col] = true;
            }
            // LEFT
            if(col-1 >= 0 && grid[row][col-1] == '1' && !visited[row][col-1]) {
                q1.add(row);
                q2.add(col-1);
                visited[row][col-1] = true;
            }
            // RIGHT
            if(col+1 < n && grid[row][col+1] == '1' && !visited[row][col+1]) {
                q1.add(row);
                q2.add(col+1);
                visited[row][col+1] = true;
            }
        }
    }
}
