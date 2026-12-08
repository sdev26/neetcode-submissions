class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>hs=new HashSet<>();
        int n=nums.length;
        for(int i:nums){
            hs.add(i);
        }
        int max=0;
        for(int i=0;i<n;i++){
            if(hs.contains(nums[i]-1))continue;
            int count=1,curr=nums[i]+1;
            while(hs.contains(curr)){
                count++;
                curr=curr+1;
            }
            max=Math.max(max,count);
        }
        return max;
    }
}
