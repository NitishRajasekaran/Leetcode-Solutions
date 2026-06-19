class Node
{
    int key , val;
    Node next , prev;
    Node(int key , int val)
    {
        this.val = val;
        this.key = key;
        this.prev = null;
        this.next = null;
    }
    Node(){

    }
}
class LRUCache {
    HashMap<Integer,Node> hm = new HashMap<>();
    int capacity;
    Node head,tail;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        head = new Node(0,0);
        tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }
    void insert(Node node){
        node.next = head.next;
        head.next = node;
        node.prev = head;
        node.next.prev = node;
    }
    void remove(Node node){
        Node pre = node.prev;
        Node nxt = node.next;
        pre.next = nxt;
        nxt.prev = pre;

    }
    
    public int get(int key) {
        if(!hm.containsKey(key))
        {
            return -1;
        }
        Node cur = hm.get(key);
        remove(cur);
        insert(cur);
        return cur.val;
    }
    
    public void put(int key, int value) {
        if(hm.containsKey(key))
        {
            Node cur = hm.get(key);
            cur.val = value;
            remove(cur);
            insert(cur);
        }
        else
        {
            if(capacity == hm.size())
            {
                Node lru = tail.prev;
                remove(lru);
                hm.remove(lru.key);
              

            }
              Node mru = new Node(key,value);
              insert(mru);
              hm.put(mru.key,mru);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
