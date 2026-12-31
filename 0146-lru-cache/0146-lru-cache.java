class Node {
    Node prev;
    Node next;
    int key;
    int val;

    public Node(int key, int value) {
        this.next = null;
        this.prev = null;
        this.key = key;
        this.val = value;
    }
}

class LRUCache {
    Map<Integer, Node> map;
    Node head;
    Node tail;
    int capacity;

    public LRUCache(int capacity) {
        map = new HashMap<>();
        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        Node node = map.get(key);
        deleteNode(node);
        insertAfterHead(node);
        return node.val;
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.val = value ;
            deleteNode(node);
            insertAfterHead(node);
            return ; 
        } else {
            if (map.size() == capacity) {
                Node node = tail.prev;
                map.remove(node.key);
                deleteNode(node);
            }
        }
        Node newNode = new Node(key, value);
        map.put(key, newNode);
        insertAfterHead(newNode);
    }

    public void insertAfterHead(Node node) {
        Node Current_head = head.next;
        head.next = node;
        node.next = Current_head;
        Current_head.prev = node;
        node.prev = head;
    }

    public void deleteNode(Node node) {
        Node prev_node = node.prev;
        Node next_node = node.next;
        prev_node.next = next_node;
        next_node.prev = prev_node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */