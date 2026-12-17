class Solution {
    public int arrangeCoins(int n) {
        long left = 0;
        long right = n;
        while (left <= right) {
            long k = left + (right - left) / 2;
            long coinsNeeded = k * (k + 1) / 2;
            if (coinsNeeded == n) {
                return (int) k;
            } else if (coinsNeeded < n) {
                left = k + 1;
            } else {
                right = k - 1;
            }
        }
        return (int) right;
    }
}