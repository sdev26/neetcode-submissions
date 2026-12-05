class Solution {
    public int longestConsecutive(int[] nums) {
        int max=Integer.MIN_VALUE;
        HashSet<Integer>hs=new HashSet<>();
        for(int i:nums){
            hs.add(i);
        }
        for(int i=0;i<nums.length;i++){
            if(!hs.contains(nums[i]-1)){
                int count=0,start=nums[i];
                while(hs.contains(start)){
                    count++;
                    start++;
                }
                max=Math.max(max,count);
            }
        }
        return max==Integer.MIN_VALUE?0:max;
    }
}
