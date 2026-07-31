class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
            int low = 0;

    int high = matrix.length*matrix[0].length -1;
    int col_len = matrix[0].length;
    while(low<=high){
        int mid = low + (high - low)/2;
        int row = mid/col_len;
        int col = mid % col_len;
        if(matrix[row][col] == target) return true;
        else if(matrix[row][col] < target){
            low = mid+1;
        }
        else{
            high = mid-1;
        }
    }
    /*
    flatten, 
    do binary search, 
    then build back the matrix
     */
    return false;
    }
}
