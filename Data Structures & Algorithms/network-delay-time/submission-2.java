class Solution {
    class Pair{
        int v,w;
        Pair(int v,int w){
            this.v=v;
            this.w=w;
        }
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<Pair>>adj=new ArrayList<>();
        for(int i=0;i<n+1;i++){
            adj.add(new ArrayList<>());
        }
        for(int e[]:times){
            int u=e[0];
            int v=e[1];
            int w=e[2];
            adj.get(u).add(new Pair(v,w));
        }
        int dist[]=new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[k]=0;
        PriorityQueue<Pair>pq=new PriorityQueue<>((a,b)->Integer.compare(a.w,b.w));
        pq.add(new Pair(k,0));
        while(!pq.isEmpty()){
            Pair curr=pq.poll();
            int u=curr.v;
            int w=curr.w;
            if(dist[u]<w)continue;
            for(Pair t:adj.get(u)){
                if(w+t.w<dist[t.v]){
                    dist[t.v]=w+t.w;
                    pq.add(new Pair(t.v,w+t.w));
                }
            }
        }
        int max=Integer.MIN_VALUE;
     for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            max = Math.max(max, dist[i]);
        }
        return max;
    }
}
