class Solution {
    public int numRookCaptures(char[][] board) {
        int ans = 0;
        int row = board.length;
        int col = board[0].length;

        int rRow = 0;
        int rCol = 0;

        boolean getCheck=false;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (board[i][j] == 'R') {
                    rRow = i;
                    rCol = j;
                    getCheck=true;
                    break;
                }
            }
            if(getCheck){
                break;
            }
        }
        System.out.println(rRow + " " + rCol);

        //up
        for (int i = rRow - 1; i >= 0; i--) {
            if (board[i][rCol] == 'B')
                break;
            if (board[i][rCol] == 'p') {
                ans++;
                break;
            }
        }
        // down
        for (int i = rRow + 1; i < row; i++) {
            if (board[i][rCol] == 'B')
                break;
            if (board[i][rCol] == 'p') {
                ans++;
                break;
            }
        }
        //left
        for (int i = rCol - 1; i >= 0; i--) {
            if (board[rRow][i] == 'B') {
                break;
            }
            if (board[rRow][i] == 'p') {
                ans++;
                break;
            }
        }
        //right
        for (int i = rCol + 1; i < col; i++) {
            if (board[rRow][i] == 'B') {
                break;
            }
            if (board[rRow][i] == 'p') {
                ans++;
                break;
            }
        }

        return ans;
    }
}