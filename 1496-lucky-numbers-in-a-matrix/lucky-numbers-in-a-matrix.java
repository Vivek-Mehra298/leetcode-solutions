class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        ArrayList<Integer>list=new ArrayList<>();

        int row=matrix.length;
        int col=matrix[0].length;

        for(int i=0;i<row;i++)
        {
            int minCol=-1;
            int min=Integer.MAX_VALUE;
            for(int j=0;j<col;j++){
                if(min>matrix[i][j]){
                    min=matrix[i][j];
                    minCol=j;
                }
            }
            int max=Integer.MIN_VALUE;
            for(int j=0;j<row;j++)
            {
                if(max<matrix[j][minCol]){
                     max=matrix[j][minCol];
                }
            }
            if(min==max){
                list.add(min);
            }
        }
        return list;
    }
}