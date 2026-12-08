class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low=0,high=0;
        for(int i:weights){
            low=Math.max(low,i);
            high+=i;
        }
        while(low<high){
            int mid=low+(high-low)/2;
            int count = 1, curr = 0;
            
        for(int i : weights) {
            if(curr + i > mid) {
                count++;
                curr = i;
            }
            else {
                curr += i;
            }
        }
            if(count<=days){
                high=mid;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}