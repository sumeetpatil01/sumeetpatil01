"""LeetCode 78. Subsets (Medium)

Approach (backtracking, include/exclude by start index): every subset is
recorded at the moment we visit it, starting with the empty set. From a
given start index we may append any later element and recurse past it,
so elements are only ever taken in input order and no subset is built
twice in a different order. Removing the appended element after the
recursive call restores the prefix for the next sibling choice.
Time O(n * 2^n) -- 2^n subsets, each copied in O(n); space O(n) for the
recursion stack, output aside.
"""


class Solution:
    def subsets(self, nums: list[int]) -> list[list[int]]:
        result: list[list[int]] = []
        current: list[int] = []

        def backtrack(start: int) -> None:
            result.append(current.copy())
            for i in range(start, len(nums)):
                current.append(nums[i])
                backtrack(i + 1)
                current.pop()

        backtrack(0)
        return result


if __name__ == "__main__":
    sol = Solution()
    assert sorted(map(tuple, sol.subsets([1, 2, 3]))) == sorted(
        map(tuple, [[], [1], [2], [1, 2], [3], [1, 3], [2, 3], [1, 2, 3]])
    )
    assert sorted(map(tuple, sol.subsets([0]))) == [(), (0,)]
    assert sol.subsets([]) == [[]]
    # n distinct elements give exactly 2^n subsets, none repeated.
    five = sol.subsets([1, 2, 3, 4, 5])
    assert len(five) == 32 and len({tuple(s) for s in five}) == 32
    print("Subsets: OK")
