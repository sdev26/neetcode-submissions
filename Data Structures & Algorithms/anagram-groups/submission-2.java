class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>hm=new HashMap<>();
        for(String word:strs){
            int freq[]=new int[26];
            for(char c:word.toCharArray()){
                freq[c-'a']++;
            }
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<26;i++){
                if(freq[i]!=0){
                    sb.append((char)'a'+i);
                    sb.append('#');
                    sb.append(freq[i]);
                    sb.append('#');
                }
            }
            String key=sb.toString();
            if(!hm.containsKey(key)){
                hm.put(key,new ArrayList<>());
            }
            hm.get(key).add(word);
        }
        return new ArrayList<>(hm.values());
    }
}
