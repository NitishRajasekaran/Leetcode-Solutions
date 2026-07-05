class Solution {
    public int[] findDegrees(int[][] matrix) {
        int[] n = new int[matrix.length];
        for(int j = 0; j < matrix.length ; j++){
            for(int i = 0 ; i < matrix[j].length ; i++){
                n[j] += matrix[j][i];
            }
        }
        return n;
    }
}
