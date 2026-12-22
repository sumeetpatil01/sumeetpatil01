import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 128. Longest Consecutive Sequence (Medium)
 *
 * Approach: put every value in a HashSet for O(1) lookups. Only start
 * counting from a value whose predecessor is absent, so each run is
 * walked exactly once from its first element instead of being re-walked
 * from every member.
 * Time O(n), space O(n).
 */
class LongestConsecutiveSequence {
    public int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for (int n : nums) {
            values.add(n);
        }

        int longest = 0;
        for (int value : values) {
            if (values.contains(value - 1)) {
                continue; // not the start of a run
            }
            int length = 1;
            while (values.contains(value + length)) {
                length++;
            }
            longest = Math.max(longest, length);
        }
        return longest;
    }

    public static void main(String[] args) {
        LongestConsecutiveSequence sol = new LongestConsecutiveSequence();
        System.out.println(sol.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2})); // 4
        System.out.println(
                sol.longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1})); // 9
        System.out.println(sol.longestConsecutive(new int[]{})); // 0
        System.out.println(sol.longestConsecutive(new int[]{1, 1, 1})); // 1
    }
}
