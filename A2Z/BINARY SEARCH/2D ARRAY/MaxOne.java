class Solution {
    public int rowWithMax1s(int[][] mat) {
        int maxOne = 0;
        int result = -1;

        for (int i = 0; i < mat.length; i++) {
            int summ = 0;
            for (int j = mat[i].length - 1; j >= 0; j--) {
                if (mat[i][j] == 1) {
                    summ++;
                } else {
                    break;
                }
            }
            if (summ > maxOne) {
                maxOne = summ;
                result = i;
            }
        }
        return result;
    }
}