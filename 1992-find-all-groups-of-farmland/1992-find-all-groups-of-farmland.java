import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        List<int[]> list = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int r1 = i;
                    int c1 = j;

                    // Find bottom-right column
                    int c2 = j;
                    while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                        c2++;
                    }

                    // Find bottom-right row
                    int r2 = i;
                    while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                        r2++;
                    }

                    // Store coordinates
                    list.add(new int[]{r1, c1, r2, c2});

                    // Mark this group as visited
                    for (int x = r1; x <= r2; x++) {
                        for (int y = c1; y <= c2; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }
}