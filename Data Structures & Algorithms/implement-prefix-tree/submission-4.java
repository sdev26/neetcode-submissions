class PrefixTree {
    TrieNode trieNode;
    class TrieNode{
        TrieNode[]children=new TrieNode[26];
        boolean isEnd;
    }
    public PrefixTree() {
         trieNode=new TrieNode();
    }

    public void insert(String word) {
        TrieNode curr=trieNode;
        for(char c:word.toCharArray()){
            int indx=c-'a';
            if(curr.children[indx]==null)
                curr.children[indx]=new TrieNode();
            curr=curr.children[indx];
        }
        curr.isEnd=true;
    }

    public boolean search(String word) {
        TrieNode res=findNode(word);
        if(res!=null&&res.isEnd)
            return true;
        return false;
    }

    public boolean startsWith(String prefix) {
        TrieNode res=findNode(prefix);
        if(res!=null)
            return true;
        return false;
    }
    public TrieNode findNode(String word){
        TrieNode curr=trieNode;
        for(char c:word.toCharArray()){
            int indx=c-'a';
            if(curr.children[indx]==null)
                return null;
            curr=curr.children[indx];
        }
        return curr;
    }
}
