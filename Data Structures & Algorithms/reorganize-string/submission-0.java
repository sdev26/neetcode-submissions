class Solution {
    public String reorganizeString(String s) {
        HashMap<Character,Integer>hm=new HashMap<>();
        int n=s.length();
        for(char c:s.toCharArray()){
            hm.put(c,(hm.getOrDefault(c,0))+1);
        }
        int max=0;
        for(char i:hm.keySet()){
            max=Math.max(max,hm.get(i));
        }
        if(max>(n+1)/2)
            return "";
        StringBuilder sb=new StringBuilder();
        PriorityQueue<Character>pq=new PriorityQueue<>((a,b)->hm.get(b)-hm.get(a));
        char prev='!';
        for(Character c:hm.keySet()){
            pq.add(c);
        }
        while(!pq.isEmpty()){
            char curr=pq.poll();
            sb.append(curr);
            hm.put(curr,hm.get(curr)-1);
            if(prev!='!'&&hm.get(prev)>0){
                pq.add(prev);
            }
            prev=curr;
        }
        return sb.toString();
    }
}