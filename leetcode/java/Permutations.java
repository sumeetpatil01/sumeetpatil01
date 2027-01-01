import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 46. Permutations (Medium)
 *
 * Approach (backtracking with a used-marker): build the current ordering
 * one element at a time. At each position try every value not yet used,
 * mark it, recurse to fill the next position, then unmark it so sibling
 * branches can use it. When the ordering is as long as the input it is a
 * complete permutation, so record a copy (the list itself keeps mutating).
 * Time O(n * n!) -- n! orderings, each copied in O(n); space O(n) for the
 * recursion stack and markers, output aside.
 */
public class Permutations {

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, boolean[] used,
                           List<Integer> current, List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;
            current.add(nums[i]);
            backtrack(nums, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        Permutations sol = new Permutations();
        assert sol.permute(new int[]{1, 2, 3}).size() == 6;
        assert sol.permute(new int[]{1, 2, 3}).contains(List.of(3, 1, 2));
        assert sol.permute(new int[]{0, 1}).size() == 2;
        assert sol.permute(new int[]{1}).equals(List.of(List.of(1)));
        assert sol.permute(new int[]{}).equals(List.of(List.of()));
        assert sol.permute(new int[]{1, 2, 3, 4}).size() == 24;
        System.out.println("Permutations: OK");
    }
}
