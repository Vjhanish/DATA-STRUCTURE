class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dp1 = new int[m][n], dp2 = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp1[i][j] = grid[i][j];
                dp2[i][j] = grid[i][j];
            }
        }
        int res = 0;
        // normal pyramid
        for (int i = m-2; i >= 0; i--) {
            for (int j = 1; j < n-1; j++) {
                if (dp1[i][j] > 0) {
                    dp1[i][j] = Math.min(dp1[i+1][j], Math.min(dp1[i+1][j-1], dp1[i+1][j+1])) + 1;
                    res += dp1[i][j]-1;
                }
            }
        }
        // inverse pyramid
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n-1; j++) {
                if (dp2[i][j] > 0) {
                    dp2[i][j] = Math.min(dp2[i-1][j], Math.min(dp2[i-1][j-1], dp2[i-1][j+1])) + 1;
                    res += dp2[i][j]-1;
                }
            }
        }
        return res;
    }
}