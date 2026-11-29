class Solution {
    class DSU{
        int []parent;
        int []size;
        DSU(int n){
            parent=new int[n];
            size=new int[n];
            for(int i=0;i<n;i++){
                parent[i]=i;
                size[i]=1;
            }
        }
        public int find(int x){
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
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        HashMap<String,Integer>emailToId=new HashMap<>();
        HashMap<String,String>emailToName=new HashMap<>();
        int id=0;
        for(List<String>account:accounts){
            String name=account.get(0);
            for(int i=1;i<account.size();i++){
                String email=account.get(i);
                if(!emailToId.containsKey(email)){
                    emailToId.put(email,id++);
                }
                emailToName.put(email,name);
            }
        }
        DSU dsu=new DSU(id);
        for(List<String>account:accounts){
            String firstEmail=account.get(1);
            int firstId=emailToId.get(firstEmail);
            for(int i=2;i<account.size();i++){
                String email=account.get(i);
                dsu.union(firstId,emailToId.get(email));
            }
        }
        HashMap<Integer,List<String>>groups=new HashMap<>();
        for(String email:emailToId.keySet()){
            int root=dsu.find(emailToId.get(email));
            if(!groups.containsKey(root)){
                groups.put(root,new ArrayList<>());
            }
            groups.get(root).add(email);
        }
        List<List<String>>result=new ArrayList<>();
        for(List<String>emails:groups.values()){
            Collections.sort(emails);
            List<String>mergedAccounts=new ArrayList<>();
            String name=emailToName.get(emails.get(0));
            mergedAccounts.add(name);
            for(String email:emails){
                mergedAccounts.add(email);
            }
            result.add(mergedAccounts);
        }
        return result;

    }
}
