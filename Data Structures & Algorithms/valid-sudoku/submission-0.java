class Solution {
    public boolean isValidSudoku(char[][] board) {
        int rows[]= new int[9];
        int cols[]= new int[9];
        int box[]=new int[9];

        for(int r=0;r<9;r++){
            for(int c=0;c<9;c++){
                char val=board[r][c];

                if(val=='.')
                continue;

                int bit=1<<(val-'1');
                int boxidx=(r/3)*3+(c/3);

                if((rows[r]&bit)!=0 || (cols[c]&bit)!=0 || (box[boxidx]& bit)!=0){
                    return false;
                }
                rows[r]|=bit;
                cols[c]|=bit;
                box[boxidx]|=bit;
            }
        }
        return true;
    }
}
