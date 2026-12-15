// 3 ms | 90.4 MB
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        List<int[]> res = new ArrayList<>();

        for (int r1 = 0; r1 < m; r1++) {
            for (int c1 = 0; c1 < n; c1++) {
                if (land[r1][c1] == 1) {
                    int r2 = r1, c2 = c1;

                    while (r2 + 1 < m && land[r2 + 1][c1] == 1) r2++;
                    while (c2 + 1 < n && land[r1][c2 + 1] == 1) c2++;

                    // Mark the rectangle as visited
                    for (int i = r1; i <= r2; i++) {
                        for (int j = c1; j <= c2; j++) {
                            land[i][j] = 0;
                        }
                    }

                    res.add(new int[]{r1, c1, r2, c2});
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}
