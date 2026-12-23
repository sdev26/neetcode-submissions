class Solution {
    public long maximumCoins(int[][] coins, int k) {
        Arrays.sort(coins,(a,b)->a[0]-b[0]);
        int n=coins.length;
        long[]prefix=new long[n+1];
        for(int i=0;i<n;i++){
            long count=coins[i][1]-coins[i][0]+1;
            prefix[i+1]=prefix[i]+count*coins[i][2];
        }
        long ans=0;
        for(int i=0;i<n;i++){
            long left=coins[i][0];
            long right=coins[i][1];
            ans=Math.max(ans,getCoins(left,coins,prefix,k));
            ans=Math.max(ans,getCoins(right-k+1,coins,prefix,k));
        }
        return ans;
    }
    public long getCoins(long start,int[][]coins,long[]prefix,int k){
        long end = start + k - 1;
        int n = coins.length;

        // First interval whose end >= start
        int low = 0, high = n;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (coins[mid][1] < start) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        int first = low;

        // First interval whose start > end
        low = 0;
        high = n;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (coins[mid][0] <= end) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        int last = low - 1;

        if (first > last || first == n) return 0;

        if (first == last) {
            long overlap = Math.max(0,
                Math.min(end, coins[first][1])
                - Math.max(start, coins[first][0]) + 1);

            return overlap * coins[first][2];
        }

        long firstCoins =
            (coins[first][1] - Math.max(start, coins[first][0]) + 1L)
            * coins[first][2];

        long lastCoins =
            (Math.min(end, coins[last][1]) - coins[last][0] + 1L)
            * coins[last][2];

        long middleCoins = prefix[last] - prefix[first + 1];

        return firstCoins + middleCoins + lastCoins;
    }
}
