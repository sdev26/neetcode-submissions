class LRUCache {
    class Node{
        int key,value;
        Node(int key,int value){
            this.key=key;
            this.value=value;
        }
        Node next,prev;
    }
    HashMap<Integer,Node>hm;
    Node head,tail;
    int capacity;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        hm=new HashMap<>();
        head=new Node(0,0);
        tail=new Node(0,0);
        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        if(!hm.containsKey(key))
            return -1;
        Node curr=hm.get(key);
        remove(curr);
        insertFromBeginning(curr);
        return curr.value;
    }
    
    public void put(int key, int value) {
        if(hm.containsKey(key)){
            Node curr=hm.get(key);
            curr.value=value;
            remove(curr);
            insertFromBeginning(curr);
            return;
        }
        if(capacity==hm.size()){
            Node lru=tail.prev;
            remove(lru);
            hm.remove(lru.key);
        }
        Node curr=new Node(key,value);
        insertFromBeginning(curr);
        hm.put(key,curr);
    }
    public void remove(Node curr){
        if(curr==null)return;
        Node prev=curr.prev;
        Node next=curr.next;
        prev.next=next;
        next.prev=prev;
    }
    public void insertFromBeginning(Node curr){
        Node temp=head.next;
        head.next=curr;
        curr.prev=head;
        curr.next=temp;
        temp.prev=curr;
        
    }
}
