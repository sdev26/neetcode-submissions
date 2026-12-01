class Solution {
    public int maxProduct(int[] nums) {
        int minProduct=1;
        int maxProduct=1;
        int ans=nums[0];
        for(int i:nums){
        int tempMin = Math.min(i, Math.min(i * minProduct, i * maxProduct));
        int tempMax = Math.max(i, Math.max(i * minProduct, i * maxProduct));
            minProduct=tempMin;
            maxProduct=tempMax;
            ans=Math.max(ans,maxProduct);
        }
        return ans;
    }
}
