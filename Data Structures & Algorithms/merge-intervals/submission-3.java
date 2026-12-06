class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        ArrayList<int[]>ans=new ArrayList<>();
        int start[]=intervals[0];
        for(int i=0;i<intervals.length;i++){
            int curr[]=intervals[i];
            if(curr[0]<=start[1]){
                start[1]=Math.max(curr[1],start[1]);
                start[0]=Math.min(curr[0],start[0]);
            }
            else{
                ans.add(start);
                start=curr;
            }
        }
        ans.add(start);
        int res[][]=new int[ans.size()][2];
        for(int i=0;i<res.length;i++){
            res[i]=ans.get(i);
        }
        return res;
    }
}
