class Solution {
    public long maximumCoins(int[][] coins, int k) {
        int n=coins.length;
        Arrays.sort(coins,(a,b)->a[0]-b[0]);
        long pref[]=new long[n+1];
        for(int i=0;i<n;i++){
          long len=(long)coins[i][1]-coins[i][0]+1;
          pref[i+1]=pref[i]+len*coins[i][2];
        }
        long ans=0;
        for(int i=0;i<n;i++){
          long l=coins[i][0];
          long r=coins[i][1];
          ans=Math.max(ans,getSum(l,l+k-1,coins,pref));
          ans=Math.max(ans,getSum((r-k+1),r,coins,pref));
        }
        return ans;
    }
    public long getSum(long l,long r,int[][]coins,long[]pref){
      return getPrefix(r,coins,pref)-getPrefix(l-1,coins,pref); 
    }
    public long getPrefix(long x,int[][]coins,long[]pref){
      int indx=-1;
      int low=0,high=coins.length-1;
      while(low<=high){
        int mid=low+(high-low)/2;
        if(coins[mid][0]<=x){
          indx=mid;
          low=mid+1;
        }
        else{
          high=mid-1;
        }
      }
      if(indx==-1)return 0;
      long sum=pref[indx];
      long end=Math.min(x,coins[indx][1]);
      if(end>=coins[indx][0]){
        sum+=(end-coins[indx][0]+1)*coins[indx][2];
      }
      return sum;
    }
}
