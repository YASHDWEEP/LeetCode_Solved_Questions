import java.util.*;

class Node {
    int key;
    int val;
    int freq;

    Node prev;
    Node next;

    public Node(int key, int value) {
        this.key = key;
        this.val = value;
        this.freq = 1;
        this.prev = null;
        this.next = null;
    }
}

class DLL {

    Node head;
    Node tail;
    int size;

    public DLL() {
        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;

        size = 0;
    }

    public void insertAfterHead(Node node) {

        Node currentHead = head.next;

        head.next = node;
        node.next = currentHead;
        currentHead.prev = node;
        node.prev = head;

        size++;
    }

    public void deleteNode(Node node) {

        Node prevNode = node.prev;
        Node nextNode = node.next;

        prevNode.next = nextNode;
        nextNode.prev = prevNode;

        size--;
    }
}

class LFUCache {

    Map<Integer, Node> map;
    Map<Integer, DLL> freqMap;

    int capacity;
    int minFreq;

    public LFUCache(int capacity) {

        this.capacity = capacity;
        this.minFreq = 0;

        map = new HashMap<>();
        freqMap = new HashMap<>();
    }

    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        updateFrequency(node);

        return node.val;
    }

    public void put(int key, int value) {

        if (capacity == 0) {
            return;
        }

        // Key already exists
        if (map.containsKey(key)) {

            Node node = map.get(key);

            node.val = value;

            updateFrequency(node);

            return;
        }

        // Cache is full
        if (map.size() == capacity) {

            DLL list = freqMap.get(minFreq);

            Node node = list.tail.prev;

            map.remove(node.key);
            list.deleteNode(node);

            if (list.size == 0) {
                freqMap.remove(minFreq);
            }
        }

        // Insert new node
        Node newNode = new Node(key, value);

        map.put(key, newNode);

        minFreq = 1;

        if (!freqMap.containsKey(1)) {
            freqMap.put(1, new DLL());
        }

        freqMap.get(1).insertAfterHead(newNode);
    }

    public void updateFrequency(Node node) {

        int oldFreq = node.freq;

        DLL oldList = freqMap.get(oldFreq);

        // Remove from current frequency list
        oldList.deleteNode(node);

        // Update minimum frequency
        if (oldList.size == 0) {

            freqMap.remove(oldFreq);

            if (minFreq == oldFreq) {
                minFreq++;
            }
        }

        // Increase frequency
        node.freq++;

        // Create new frequency list if required
        if (!freqMap.containsKey(node.freq)) {
            freqMap.put(node.freq, new DLL());
        }

        // Insert into new frequency list
        freqMap.get(node.freq).insertAfterHead(node);
    }
}