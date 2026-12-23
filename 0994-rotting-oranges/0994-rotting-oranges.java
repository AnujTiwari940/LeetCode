class Solution {
    public  class triplet{
        int row;
        int col;
        int time;
        triplet(int row,int col,int time){
            this.row=row;
            this.col=col;
            this.time=time;
        }
    }
    public int orangesRotting(int[][] grid) {
        Queue<triplet> q=new LinkedList<>();
        int m=grid.length;
        int n=grid[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){ //adding all already rotten to q
                    q.add(new triplet(i,j,0));
                }
            }
        }
            int maxtime=0;
            while(q.size()>0){
                triplet front=q.remove();
                int row=front.row, col=front.col, time=front.time;
                maxtime=Math.max(maxtime,time);
                //rotting left
                if(col-1>=0 && grid[row][col-1]==1){
                    grid[row][col-1]=2; //infected neighbour left
                    q.add(new triplet(row,col-1,time+1));
                }
                //rotting right
                if(col+1<n && grid[row][col+1]==1){
                    grid[row][col+1]=2; //infected neighbour right
                    q.add(new triplet(row,col+1,time+1));
                }
                //rotting up
                if(row-1>=0 && grid[row-1][col]==1){
                    grid[row-1][col]=2; //infected neighbour up
                    q.add(new triplet(row-1,col,time+1));
                }
                //rotting down
                if(row+1<m && grid[row+1][col]==1){
                    grid[row+1][col]=2; //infected neighbour down
                    q.add(new triplet(row+1,col,time+1));
                }
            }
            // Check fresh oranges if present means not rotten after bfs completed so return -1
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    if(grid[i][j]==1)return -1;
                }
            }
        return maxtime;
    }       
}