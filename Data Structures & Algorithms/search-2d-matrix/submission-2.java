class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int mid;
        int row=matrix.length;
        int col=matrix[0].length;
        int low = 0;
        int high = row*col-1; //NOT matrix.length-1;

        int element;
        while(low<=high){
            mid = low + (high-low)/2;
            row = mid/matrix[0].length;
            col = mid%matrix[0].length;
            element = matrix[row][col];
            if(element==target){
                return true;
            }
            else if(element<target){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return false;        
    }
}
