class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]>al=new ArrayList<>();
        for(int curr[]:intervals){
            if(curr[1]<newInterval[0])
                al.add(curr);
            else if (curr[0]>newInterval[1]){
                al.add(newInterval);
                newInterval=curr;
            }
            else{
                newInterval[0]=Math.min(curr[0],newInterval[0]);
                newInterval[1]=Math.max(curr[1],newInterval[1]);
            }
        }
        al.add(newInterval);
        int ans[][]=new int[al.size()][2];
        for(int i=0;i<al.size();i++){
            ans[i]=al.get(i);
        }
        return ans;
    }
}
