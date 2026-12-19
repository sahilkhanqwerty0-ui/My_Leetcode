class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] a = new long[n + 1];
        long[] b = new long[n + 1];
        long[] dp = new long[n + 1];

        for (int i = 0; i < n; i++) {
            a[i + 1] = a[i] + nums[i];
            b[i + 1] = b[i] + cost[i];
        }

        for (int i = n - 1; i >= 0; i--) {
            dp[i] = Long.MAX_VALUE;

            for (int j = i; j < n; j++) {
                long curr = a[j + 1] * (b[j + 1] - b[i])
                          + (long) k * (b[n] - b[i])
                          + dp[j + 1];

                dp[i] = Math.min(dp[i], curr);
            }
        }

        return dp[0];
    }
}