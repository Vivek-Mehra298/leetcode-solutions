class Solution {
    public int[][] imageSmoother(int[][] img) {
        int row=img.length;
        int col=img[0].length;

        int ans[][]=new int[row][col];

        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                int sum=img[i][j];
                int count=1;
                // top-left
                if(i-1>=0 && j-1>=0){
                    sum+=img[i-1][j-1];
                    count++;
                }
                //top-center
                if(i-1>=0){
                    sum+=img[i-1][j];
                    count++;
                }
                //top-right
                if(i-1>=0 && j+1<col){
                   sum+=img[i-1][j+1];
                   count++;
                }
                // left
                if(j-1>=0){
                   sum+=img[i][j-1];
                   count++;
                }
                //right
                if(j+1<col){
                    sum+=img[i][j+1];
                    count++;
                }
                // left-bottom
                if(i+1<row && j-1>=0){
                    sum+=img[i+1][j-1];
                    count++;
                }
                //left-center
                if(i+1<row){
                    sum+=img[i+1][j];
                    count++;
                }
                //right-bottom
                if(i+1<row && j+1<col){
                    sum+=img[i+1][j+1];
                    count++;
                }
                ans[i][j]=sum/count;
            }
        }
        return ans;
    }
}