class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int xlo = 0;
        int xhi = matrix[0].length - 1;
        int xmid;
        int ylo = 0;
        int yhi = matrix.length - 1;
        int ymid;
        int row = 0;

        while (yhi >= ylo) {
            ymid = ylo + (yhi - ylo) / 2;
            if (matrix[ymid][0] <= target && target <= matrix[ymid][matrix[0].length - 1]) {
                row = ymid;
                break;
            } else if (matrix[ymid][0] > target) {
                yhi = ymid - 1;
            } else if (matrix[ymid][matrix[0].length - 1] < target) {
                ylo = ymid + 1;
            }
        }

        System.out.println(row);

        while (xlo <= xhi) {
            xmid = xlo + (xhi - xlo) / 2;
            if (matrix[row][xmid] == target) {
                return true;
            } else if (matrix[row][xmid] < target) {
                xlo = xmid + 1;
            } else if (matrix[row][xmid] > target) {
                xhi = xmid - 1;
            } 
        }

        return false;
    }
}
