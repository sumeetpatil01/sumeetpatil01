import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 56. Merge Intervals (Medium)
 *
 * Approach: sort the intervals by start time, then sweep once keeping the
 * last merged interval. If the next interval starts at or before the
 * current merged interval ends, they overlap (touching counts, e.g. [1,4]
 * and [4,5]), so extend the end to the later of the two ends. Otherwise
 * the next interval is disjoint and starts a new merged interval. Sorting
 * is what makes the single pass correct: after it, any interval that could
 * overlap the current one must come next.
 * Time O(n log n) for the sort, space O(n) for the output.
 */
class MergeIntervals {
    public int[][] merge(int[][] intervals) {
        if (intervals.length == 0) {
            return new int[0][];
        }
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        merged.add(new int[] {intervals[0][0], intervals[0][1]});
        for (int i = 1; i < intervals.length; i++) {
            int[] last = merged.get(merged.size() - 1);
            if (intervals[i][0] <= last[1]) {
                last[1] = Math.max(last[1], intervals[i][1]);
            } else {
                merged.add(new int[] {intervals[i][0], intervals[i][1]});
            }
        }
        return merged.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        MergeIntervals sol = new MergeIntervals();
        System.out.println(Arrays.deepToString(
                sol.merge(new int[][] {{1, 3}, {2, 6}, {8, 10}, {15, 18}}))); // [[1, 6], [8, 10], [15, 18]]
        System.out.println(Arrays.deepToString(
                sol.merge(new int[][] {{1, 4}, {4, 5}}))); // [[1, 5]]
        System.out.println(Arrays.deepToString(
                sol.merge(new int[][] {{4, 7}, {1, 4}}))); // [[1, 7]]
        System.out.println(Arrays.deepToString(
                sol.merge(new int[][] {{1, 4}, {2, 3}}))); // [[1, 4]]
        System.out.println(Arrays.deepToString(
                sol.merge(new int[][] {{1, 4}, {5, 6}}))); // [[1, 4], [5, 6]]
        System.out.println(Arrays.deepToString(
                sol.merge(new int[][] {}))); // []
    }
}
