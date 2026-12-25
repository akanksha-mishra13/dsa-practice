import java.util.*;

class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;

        int[][] result = new int[rows][cols];
        Queue<int[]> queue = new LinkedList<>();

        int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1}
        };

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (mat[i][j] == 0) {
                    queue.offer(new int[]{i, j});
                } else {
                    result[i][j] = -1;
                }
            }
        }

        while (!queue.isEmpty()) {
            int[] current = queue.poll();

            for (int[] dir : directions) {
                int r = current[0] + dir[0];
                int c = current[1] + dir[1];

                if (r >= 0 && r < rows &&
                    c >= 0 && c < cols &&
                    result[r][c] == -1) {

                    result[r][c] = result[current[0]][current[1]] + 1;
                    queue.offer(new int[]{r, c});
                }
            }
        }

        return result;
    }
}