class Solution {
    public int[] findBall(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;

        int[] ans=new int[n];

        for(int startCol=0;startCol<n;startCol++)
        {
            int col=startCol;

            for(int row=0;row<m;row++)
            {
                int direction=grid[row][col];
                int nextCol=col+direction;
                
                // condition for colliding - when balls hit from wall or get stuch in V shaped
                if(nextCol<0 || nextCol>=n || grid[row][nextCol]!=direction){
                    col=-1;
                    break;
                }
                col=nextCol;
            }
            ans[startCol]=col;
        }        
        return ans;
    }
}