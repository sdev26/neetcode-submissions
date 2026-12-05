class Solution {
    public int[][] merge(int[][] intervals) {
        ArrayList<ArrayList<Integer>>al=new ArrayList<>();
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        int start[]=intervals[0];
        for(int arr[]:intervals){
           
            int left=arr[0];
            int right=arr[1];
            if(left<=start[1]){
                start[0]=Math.min(left,start[0]);
                start[1]=Math.max(start[1],right);
            }
            else{
                ArrayList<Integer>t=new ArrayList<>();
                t.add(start[0]);
                t.add(start[1]);
                al.add(t);
                start=arr;
            }
        }
        ArrayList<Integer>t=new ArrayList<>();
                t.add(start[0]);
                t.add(start[1]);
                al.add(t);

        int [][]ans=new int[al.size()][2];
        for(int i=0;i<ans.length;i++){
                ArrayList<Integer>t1=al.get(i);
                ans[i][0]=t1.get(0);
                ans[i][1]=t1.get(1);
        }
        return ans;
    }
}
