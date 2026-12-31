/**
 * LeetCode 322. Coin Change (Medium)
 *
 * Approach (bottom-up dynamic programming): let dp[a] be the fewest coins
 * needed to make amount a. dp[0] = 0, and for every larger amount we try
 * each coin as the last coin used: dp[a] = 1 + min(dp[a - coin]) over
 * coins that fit. Amounts that cannot be formed stay at a sentinel larger
 * than any valid answer, so an unreachable target returns -1. Building up
 * from small amounts means every sub-amount is already solved when it is
 * needed, and unlike a greedy largest-coin-first pick this is always
 * optimal (e.g. coins [1, 3, 4], amount 6: greedy gives 4+1+1, the
 * optimum is 3+3).
 * Time O(amount x coins.length), space O(amount).
 */
import java.util.Arrays;

public class CoinChange {

    public int coinChange(int[] coins, int amount) {
        int unreachable = amount + 1; // More coins than any valid answer.
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, unreachable);
        dp[0] = 0;
        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a) {
                    dp[a] = Math.min(dp[a], dp[a - coin] + 1);
                }
            }
        }
        return dp[amount] != unreachable ? dp[amount] : -1;
    }

    public static void main(String[] args) {
        CoinChange sol = new CoinChange();
        assert sol.coinChange(new int[]{1, 2, 5}, 11) == 3;
        assert sol.coinChange(new int[]{2}, 3) == -1;
        assert sol.coinChange(new int[]{1}, 0) == 0;
        // Greedy would fail here: 4+1+1 (3 coins) vs 3+3 (2 coins).
        assert sol.coinChange(new int[]{1, 3, 4}, 6) == 2;
        // Exact single coin, and amount smaller than every coin.
        assert sol.coinChange(new int[]{2, 5, 10}, 10) == 1;
        assert sol.coinChange(new int[]{5, 10}, 3) == -1;
        assert sol.coinChange(new int[]{1, 2, 5}, 100) == 20;
        System.out.println("Coin Change: OK");
    }
}
