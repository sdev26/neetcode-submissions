class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        ArrayList<int[]>al=new ArrayList<>();
        int start[]=intervals[0];
        for(int i=0;i<intervals.length;i++){
            int curr[]=intervals[i];
            if(curr[0]<=start[1]){
                start[0]=Math.min(start[0],curr[0]);
                start[1]=Math.max(start[1],curr[1]);
            }
            else{
                al.add(start);
                start=curr;
            }
        }
        al.add(start);
        int res[][]=new int[al.size()][2];
        for(int i=0;i<res.length;i++){
            res[i]=al.get(i);
        }
        return res;
    }
}
