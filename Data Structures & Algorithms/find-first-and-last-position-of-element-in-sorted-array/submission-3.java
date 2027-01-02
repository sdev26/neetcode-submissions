class Solution {
    public int[] searchRange(int[] nums, int target) {
        int f=binarySearch(nums,target,true);
        int s=binarySearch(nums,target,false);
        return new int[]{f,s};
    }
    public int binarySearch(int[]nums,int target,boolean first){
        int n=nums.length;
        int left=0,right=nums.length-1;
        int ans=-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target){
                ans=mid;
                if(first){
                    right=mid-1;
                }
                else
                    left=mid+1;
            }
            else if(nums[mid]<target){
                left=mid+1;
            }
            else
                right=mid-1;
        }
        return ans;
    }
}