// 11 ms | 65.1 MB
class Solution {
    private int countUpright(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            dp[i] = grid[i].clone();
        }

        int total = 0;
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (dp[i][j] == 1) {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j - 1], Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                    total += dp[i][j] - 1;
                }
            }
        }
        return total;
    }

    public int countPyramids(int[][] grid) {
        int ans = countUpright(grid);

        // Flip grid vertically to count inverse pyramids
        int m = grid.length;
        for (int i = 0; i < m / 2; i++) {
            int[] temp = grid[i];
            grid[i] = grid[m - 1 - i];
            grid[m - 1 - i] = temp;
        }

        ans += countUpright(grid);
        return ans;
    }
}
