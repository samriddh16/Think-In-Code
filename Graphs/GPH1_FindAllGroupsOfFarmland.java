import java.util.*;

public class GPH1_FindAllGroupsOfFarmland {
    public static void main(String[] args) {
        int[][] land = new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}};
        int m = land.length, n = land[0].length;

        int[][] visited = new int[m][n];
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (visited[i][j] == 0 && land[i][j] == 1) {
                    res.add(bfs(land, i, j, visited));
                }
            }
        }

        int[][] res1 = res.toArray(new int[res.size()][]);
        for(int[] arr:res1)
            System.out.println(Arrays.toString(arr));
    }

    public static int[] bfs(int[][] land, int x, int y, int[][] visited) {
        Queue<int[]> q = new LinkedList<>();
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        int[] result = new int[4];
        result[0] = x;
        result[1] = y;

        int lastr = x, lastc = y;
        int m = land.length, n = land[0].length;

        visited[x][y] = 1;
        q.add(new int[]{x, y});

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int[] direction : directions) {
                int new_x = curr[0] + direction[0];
                int new_y = curr[1] + direction[1];

                if (new_x < 0 || new_x >= m || new_y < 0 || new_y >= n)
                    continue;

                if (visited[new_x][new_y] == 0 && land[new_x][new_y] == 1) {
                    q.add(new int[]{new_x, new_y});
                    visited[new_x][new_y] = 1;

                    lastr = Math.max(lastr, new_x);
                    lastc = Math.max(lastc, new_y);
                }
            }
        }

        result[2] = lastr;
        result[3] = lastc;

        return result;
    }
}
