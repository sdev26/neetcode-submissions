class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer>hm=new HashMap<>();
        int max=0,left=0;
        for(int i=0;i<s.length();i++){
            if(!hm.containsKey(s.charAt(i))){
                hm.put(s.charAt(i),i);
            }
            else{
                left=Math.max(left,hm.get(s.charAt(i))+1);
                hm.put(s.charAt(i),i);
            }
            max=Math.max(max,i-left+1);
        }
        return max;
    }
}
