"""LeetCode 46. Permutations (Medium)

Approach (backtracking with a used-marker): build the current ordering
one element at a time. At each position try every value not yet used,
mark it, recurse to fill the next position, then unmark it so sibling
branches can use it. When the ordering is as long as the input it is a
complete permutation, so record a copy (the list itself keeps mutating).
Time O(n * n!) -- n! orderings, each copied in O(n); space O(n) for the
recursion stack and markers, output aside.
"""


class Solution:
    def permute(self, nums: list[int]) -> list[list[int]]:
        result: list[list[int]] = []
        current: list[int] = []
        used = [False] * len(nums)

        def backtrack() -> None:
            if len(current) == len(nums):
                result.append(current.copy())
                return
            for i, value in enumerate(nums):
                if used[i]:
                    continue
                used[i] = True
                current.append(value)
                backtrack()
                current.pop()
                used[i] = False

        backtrack()
        return result


if __name__ == "__main__":
    sol = Solution()
    assert sorted(sol.permute([1, 2, 3])) == [
        [1, 2, 3], [1, 3, 2], [2, 1, 3],
        [2, 3, 1], [3, 1, 2], [3, 2, 1],
    ]
    assert sorted(sol.permute([0, 1])) == [[0, 1], [1, 0]]
    assert sol.permute([1]) == [[1]]
    assert sol.permute([]) == [[]]
    # Distinct inputs give n! permutations, none repeated.
    four = sol.permute([1, 2, 3, 4])
    assert len(four) == 24 and len({tuple(p) for p in four}) == 24
    print("Permutations: OK")
