class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows=matrix.length;
        int columns=matrix[0].length;

        int l=0;
        int r=rows*columns-1;

        while(l<=r){
            int m=(l+r)/2;
            int x=m/columns;
            int y=m%columns;
            if(matrix[x][y]==target) return true;
            else if(matrix[x][y] < target) l=m+1;
            else r=m-1;
        }
        return false;

    }
}
