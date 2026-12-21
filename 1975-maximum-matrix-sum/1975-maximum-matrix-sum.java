class Solution {
    public long maxMatrixSum(int[][] matrix) {
        long absSum = 0;
        int negCount = 0;
        int minAbs = Integer.MAX_VALUE;

        for (int[] row : matrix) {
            for (int val : row) {
                if (val < 0) {
                    negCount++;
                }
                int absVal = Math.abs(val);
                absSum += absVal;
                if (absVal < minAbs) {
                    minAbs = absVal;
                }
            }
        }

        if (negCount % 2 == 0) {
            return absSum;
        }
        return absSum - 2L * minAbs;
    }
}
