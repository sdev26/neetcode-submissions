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
        PriorityQueue<Pair>pq=new PriorityQueue<>((a,b)->a.w-b.w);
        pq.add(new Pair(k,0));
        while(!pq.isEmpty()){
            Pair curr=pq.poll();
            if(curr.w>dist[curr.v])continue;
            for(Pair p:adj.get(curr.v)){
                if(curr.w+p.w<dist[p.v]){
                    dist[p.v]=curr.w+p.w;
                    pq.add(new Pair(p.v,dist[p.v]));
                }
            }
        }
        
        int ans=0;
for(int i=1;i<=n;i++){
    if(dist[i]==Integer.MAX_VALUE) return -1;
    ans=Math.max(ans,dist[i]);
}
return ans;
    }
}
