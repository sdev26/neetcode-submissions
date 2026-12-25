class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int window[]=intervals[0];
        ArrayList<int[]>al=new ArrayList<>();

        for(int i=1;i<intervals.length;i++){
            int curr[]=intervals[i];
            if(curr[0]<=window[1]){
                window[0]=Math.min(curr[0],window[0]);
                window[1]=Math.max(curr[1],window[1]);
            }
            else{
                al.add(window);
                window=curr;
            }
        }
        al.add(window);
        int[][]ans=new int[al.size()][2];
        for(int i=0;i<al.size();i++){
            ans[i]=al.get(i);
        }
        return ans;
    }
}
