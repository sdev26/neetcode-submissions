class Solution {
    public int trap(int[] height) {
        int leftMax=0,rightMax=0;
        int water=0;
        int left=0,right=height.length-1;
        while(left<right){
            if(height[left]<height[right]){
                leftMax=Math.max(leftMax,height[left]);
                water+=(leftMax-height[left]);left++;
            }
            else{
                rightMax=Math.max(rightMax,height[right]);
                water+=(rightMax-height[right]);right--;
            }
        }
        return water;
    }
}
