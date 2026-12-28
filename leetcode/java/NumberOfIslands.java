/**
 * LeetCode 200. Number of Islands (Medium)
 *
 * Approach (DFS flood fill): scan every cell; when an unvisited land
 * cell ('1') is found it starts a new island, so count it and
 * flood-fill the whole connected component, marking visited land as
 * '0' so it is never counted again. Connectivity is 4-directional
 * (up/down/left/right), not diagonal. Each cell is visited at most once.
 * Time O(rows * cols), space O(rows * cols) worst case for the DFS stack.
 */
public class NumberOfIslands {

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int islands = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    islands++;
                    flood(grid, r, c);
                }
            }
        }
        return islands;
    }

    private void flood(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length
                || grid[r][c] != '1') {
            return;
        }
        grid[r][c] = '0'; // mark visited
        flood(grid, r + 1, c);
        flood(grid, r - 1, c);
        flood(grid, r, c + 1);
        flood(grid, r, c - 1);
    }

    public static void main(String[] args) {
        NumberOfIslands sol = new NumberOfIslands();
        assert sol.numIslands(new char[][]{
            {'1', '1', '1', '1', '0'},
            {'1', '1', '0', '1', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '0', '0', '0'}
        }) == 1;
        assert sol.numIslands(new char[][]{
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        }) == 3;
        assert sol.numIslands(new char[][]{{'0'}}) == 0;
        assert sol.numIslands(new char[][]{{'1'}}) == 1;
        // Diagonal land cells are separate islands.
        assert sol.numIslands(new char[][]{{'1', '0'}, {'0', '1'}}) == 2;
        System.out.println("Number of Islands: OK");
    }
}
