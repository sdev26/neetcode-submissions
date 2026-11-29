class Solution {
    class DSU{
        int parent[];
        int size[];
        DSU(int n){
            parent=new int[n];
            size=new int[n];
            for(int i=0;i<n;i++){
                parent[i]=i;
                size[i]=1;
            }
        }
        public int find (int x){
            if(parent[x]==x)
                return x;
            parent[x]=find(parent[x]);
            return parent[x];
        }
        public boolean union(int x,int y){
            int findX=find(x);
            int findY=find(y);
            if(findX==findY)
                return false;
            if(size[findX]<size[findY]){
                parent[findX]=findY;
                size[findY]+=size[findX];
            }
            else{
                parent[findY]=findX;
                size[findX]+=size[findY];
            }
            return true;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        DSU dsu=new DSU(edges.length+1);
        for(int e[]:edges){
            if(!dsu.union(e[0],e[1]))
                return e;
        }
        return new int[]{};
    }
}
