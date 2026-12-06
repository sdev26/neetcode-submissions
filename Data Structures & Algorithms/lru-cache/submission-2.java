class LRUCache {
    class Node{
        int key,val;
        Node(int key,int val){
            this.key=key;
            this.val=val;
        }
        Node prev,next;
    }
    HashMap<Integer,Node>map;
    Node head,tail;
    int capacity;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        map=new HashMap<>();
        head=new Node(0,0);
        tail=new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key))
            return -1;
        Node curr=map.get(key);
        remove(curr);
        insertFromStart(curr);
        return curr.val;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node temp=map.get(key);
            temp.val=value;
            remove(temp);
            insertFromStart(temp);
            return;
        }
        if(capacity==map.size()){
            Node lru=tail.prev;
            remove(lru);
            map.remove(lru.key);
        }
        Node curr=new Node(key,value);
        insertFromStart(curr);
        map.put(key,curr);
    }
    public void remove(Node curr){
        Node prev=curr.prev;
        Node next=curr.next;
        prev.next=next;
        next.prev=prev;
    }
    public void insertFromStart(Node curr){
        Node temp=head.next;
        curr.next=temp;
        temp.prev=curr;
        head.next=curr;
        curr.prev=head;
    }
}
