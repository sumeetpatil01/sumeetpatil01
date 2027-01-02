import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 78. Subsets (Medium)
 *
 * Approach (backtracking, include/exclude by start index): every subset
 * is recorded at the moment we visit it, starting with the empty set.
 * From a given start index we may append any later element and recurse
 * past it, so elements are only ever taken in input order and no subset
 * is built twice in a different order. Removing the appended element
 * after the recursive call restores the prefix for the next sibling.
 * Time O(n * 2^n) -- 2^n subsets, each copied in O(n); space O(n) for
 * the recursion stack, output aside.
 */
public class Subsets {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start,
                           List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));
        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrack(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        Subsets sol = new Subsets();
        assert sol.subsets(new int[]{1, 2, 3}).size() == 8;
        assert sol.subsets(new int[]{1, 2, 3}).contains(List.of(1, 3));
        assert sol.subsets(new int[]{1, 2, 3}).contains(List.of());
        assert sol.subsets(new int[]{0}).equals(List.of(List.of(), List.of(0)));
        assert sol.subsets(new int[]{}).equals(List.of(List.of()));
        assert sol.subsets(new int[]{1, 2, 3, 4, 5}).size() == 32;
        System.out.println("Subsets: OK");
    }
}
