class Solution {
    public void rotate(int[][] matrix) {
        int [][] result=new int[matrix.length][matrix[0].length];
        int n=matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                result[i][j] = matrix[n - 1 - j][i];
            }
        }
        for (int i = 0; i < result.length; i++) {
            matrix[i] = result[i].clone();
        }
    }
}