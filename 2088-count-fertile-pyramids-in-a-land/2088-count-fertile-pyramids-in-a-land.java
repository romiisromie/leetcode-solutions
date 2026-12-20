class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] rev = new int[m][n];
        for (int i = 0; i < m; i++) {
            rev[i] = grid[m - 1 - i].clone();
        }
        return count(grid) + count(rev);
    }

    private int count(int[][] g) {
        int m = g.length;
        int n = g[0].length;
        int[][] dp = new int[m][n];
        int res = 0;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 0) {
                    continue;
                }
                if (i == m - 1 || j == 0 || j == n - 1) {
                    dp[i][j] = 1;
                } else {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j - 1], Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                }
                res += dp[i][j] - 1;
            }
        }
        return res;
    }
}