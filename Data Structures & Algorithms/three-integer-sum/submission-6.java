class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>>ans=new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(i>0&&nums[i]==nums[i-1])continue;
            int left=i+1,right=n-1;
            while(left<right){
                int sum=nums[i]+nums[left]+nums[right];
                if(sum==0){
                    List<Integer>t=new ArrayList<>();
                    t.add(nums[i]);t.add(nums[left]);t.add(nums[right]);
                    ans.add(t);
                    left++;right--;
                    while(left<right&&nums[left]==nums[left-1])
                        left++;
                    while(left<right&&nums[right]==nums[right+1])
                        right--;
                }
                else if(sum<0){
                    left=left+1;
                }
                else if(sum>0){
                    right=right-1;
                }
            }
        } 
        return ans;
    }
}
