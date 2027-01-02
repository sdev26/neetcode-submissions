class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int min=1,max=piles[0];
        for(int i:piles){
            max=Math.max(i,max);
        }
        while(min<max){
            int mid=min+(max-min)/2;
            int hours=0;
            for(int i:piles){
                hours+=(i+mid-1)/mid;
            }
            if(hours<=h){
                max=mid;
            }
            else{
                min=mid+1;
            }
        }
        return min;
    }
}
