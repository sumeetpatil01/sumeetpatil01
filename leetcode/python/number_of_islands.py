"""LeetCode 200. Number of Islands (Medium)

Approach (DFS flood fill): scan every cell; when an unvisited land cell
('1') is found it starts a new island, so count it and flood-fill the
whole connected component, marking visited land as '0' so it is never
counted again. Connectivity is 4-directional (up/down/left/right),
not diagonal. Each cell is visited at most once.
Time O(rows * cols), space O(rows * cols) worst case for the DFS stack.
"""


class Solution:
    def numIslands(self, grid: list[list[str]]) -> int:
        if not grid or not grid[0]:
            return 0
        rows, cols = len(grid), len(grid[0])
        islands = 0

        def flood(r: int, c: int) -> None:
            if r < 0 or r >= rows or c < 0 or c >= cols or grid[r][c] != "1":
                return
            grid[r][c] = "0"  # mark visited
            flood(r + 1, c)
            flood(r - 1, c)
            flood(r, c + 1)
            flood(r, c - 1)

        for r in range(rows):
            for c in range(cols):
                if grid[r][c] == "1":
                    islands += 1
                    flood(r, c)
        return islands


if __name__ == "__main__":
    sol = Solution()
    assert sol.numIslands([
        ["1", "1", "1", "1", "0"],
        ["1", "1", "0", "1", "0"],
        ["1", "1", "0", "0", "0"],
        ["0", "0", "0", "0", "0"],
    ]) == 1
    assert sol.numIslands([
        ["1", "1", "0", "0", "0"],
        ["1", "1", "0", "0", "0"],
        ["0", "0", "1", "0", "0"],
        ["0", "0", "0", "1", "1"],
    ]) == 3
    assert sol.numIslands([["0"]]) == 0
    assert sol.numIslands([["1"]]) == 1
    # Diagonal land cells are separate islands.
    assert sol.numIslands([["1", "0"], ["0", "1"]]) == 2
    print("Number of Islands: OK")
