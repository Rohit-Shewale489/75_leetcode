
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;

        // Store prerequisites of each node
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        // DP array
        int[] dp = new int[total];

        // Initialize with minimum values
        java.util.Arrays.fill(dp, Integer.MIN_VALUE);

        dp[0] = 0;

        // Iterate through all masks
        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            // Current processing position
            int position = Integer.bitCount(mask) + 1;

            // Try every unprocessed node
            for (int i = 0; i < n; i++) {

                // Check whether node i is already processed
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((mask & pre[i]) == pre[i]) {

                    int newMask = mask | (1 << i);

                    int profit = dp[mask] + score[i] * position;

                    dp[newMask] = Math.max(
                        dp[newMask],
                        profit
                    );
                }
            }
        }

        return dp[total - 1];
    }
}
