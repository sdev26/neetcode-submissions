class Solution {
    public long maximumCoins(int[][] coins, int k) {
 Arrays.sort(coins, (a, b) -> Integer.compare(a[0], b[0]));

        int n = coins.length;
        long[] pref = new long[n + 1];

        for (int i = 0; i < n; i++) {
            long len = (long) coins[i][1] - coins[i][0] + 1;
            pref[i + 1] = pref[i] + len * coins[i][2];
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {
            long l = coins[i][0];
            long r = coins[i][1];

            ans = Math.max(ans,
                getSum(l, l + k - 1, coins, pref));

            ans = Math.max(ans,
                getSum(r - k + 1, r, coins, pref));
        }

        return ans;
    }

    private long getSum(long l, long r, int[][] coins, long[] pref) {
        return getPrefix(r, coins, pref)
             - getPrefix(l - 1, coins, pref);
    }

    private long getPrefix(long x, int[][] coins, long[] pref) {
        int lo = 0, hi = coins.length - 1;
        int idx = -1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (coins[mid][0] <= x) {
                idx = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        if (idx == -1) return 0;

        long sum = pref[idx];
        long end = Math.min(x, (long) coins[idx][1]);

        if (end >= coins[idx][0]) {
            sum += (end - coins[idx][0] + 1) * coins[idx][2];
        }

        return sum;
    }
    }

