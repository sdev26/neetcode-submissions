class Solution {
    public int maxSubArray(int[] nums) {
        int currSum=nums[0],ans=nums[0];
        for(int i=1;i<nums.length;i++){
            currSum=Math.max(currSum+nums[i],nums[i]);
            ans=Math.max(ans,currSum);
        }
        return ans;
    }
}
