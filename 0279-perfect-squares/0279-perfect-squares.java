class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int value = 1; value <= n; value++) {
            for (int square = 1; square * square <= value; square++) {
                dp[value] = Math.min(dp[value], dp[value - square * square] + 1);
            }
        }
        return dp[n];
    }
}