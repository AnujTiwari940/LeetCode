class Solution {
    public boolean checkValidGrid(int[][] grid) {
        if (grid[0][0] != 0) return false;//1st block must start with 0
        return solve(grid, 0, 0, 0);
    }
    public boolean solve(int[][] grid, int r, int c, int count) {
        int n = grid.length;
        if (count == (n*n)-1) return true;//total last count must be one less than total number of blocks(n*n) for valid configuration 

        // All 8 possible knight moves
        if (r-2 >= 0 && c-1 >= 0 && grid[r-2][c-1] == count+1)
            return solve(grid, r-2, c-1, count+1);
        if (r-2 >= 0 && c+1 < n && grid[r-2][c+1] == count+1)
            return solve(grid, r-2, c+1, count+1);
        if (r+2 < n && c-1 >= 0 && grid[r+2][c-1] == count+1)
            return solve(grid, r+2, c-1, count+1);
        if (r+2 < n && c+1 < n && grid[r+2][c+1] == count+1)
            return solve(grid, r+2, c+1, count+1);
        if (r-1 >= 0 && c-2 >= 0 && grid[r-1][c-2] == count+1)
            return solve(grid, r-1, c-2, count+1);
        if (r-1 >= 0 && c+2 < n && grid[r-1][c+2] == count+1)
            return solve(grid, r-1, c+2, count+1);
        if (r+1 < n && c-2 >= 0 && grid[r+1][c-2] == count+1)
            return solve(grid, r+1, c-2, count+1);
        if (r+1 < n && c+2 < n && grid[r+1][c+2] == count+1)
            return solve(grid, r+1, c+2, count+1);
        return false;
    }
}