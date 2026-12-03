class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        for(int i:hm.keySet()){
            pq.add(new int[]{i,hm.get(i)});
            if(pq.size()>k)
                pq.poll();
        }
        int []ans=new int[k];
        for(int i=0;i<k;i++){
            int[]c=pq.poll();
            ans[i]=c[0];
        }
        return ans;

    }
}
