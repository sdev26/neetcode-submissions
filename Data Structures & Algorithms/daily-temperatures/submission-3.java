class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer>st=new Stack<>();
        int n=temperatures.length;
        int res[]=new int[n];
        Arrays.fill(res,0);
        for(int i=0;i<n;i++){
            while(!st.isEmpty()&&temperatures[st.peek()]<temperatures[i]){
                int indx=st.pop();
                res[indx]=i-indx;
            }
            st.push(i);
        }
        return res;
    }
}
