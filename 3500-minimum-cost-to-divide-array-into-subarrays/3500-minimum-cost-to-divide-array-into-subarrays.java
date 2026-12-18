import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            for (int r = i; r < n; r++) {
                long cur = (prefNums[r + 1] + k) * (prefCost[r + 1] - prefCost[i]);
                long extraK = k * (prefCost[n] - prefCost[r + 1]);
                dp[i] = Math.min(dp[i], cur + extraK + dp[r + 1]);
            }
        }

        return dp[0];
    }
}