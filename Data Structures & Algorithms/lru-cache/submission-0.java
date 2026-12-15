class LRUCache {
    private static class Node {
        int key;
        int val;
        Node prev;
        Node next;

        Node (int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    int capacity;
    HashMap<Integer, Node> table;
    Node head;
    Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        table = new HashMap<>();
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if (!table.containsKey(key)) {
            return -1;
        }

        Node node = table.get(key);
        unlink(node);
        append(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        if (table.containsKey(key)) {
            Node node = table.get(key);
            node.val = value;
            unlink(node);
            append(node);
            return;
        }

        Node add = new Node(key, value);
        append(add);
        table.put(key, add);

        if (table.size() > capacity) {
            Node oldest = head.next;
            unlink(oldest);
            table.remove(oldest.key);
        }
    }

    private void unlink(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = null;
        node.next = null;
    }

    private void append(Node add) {
        tail.prev.next = add;
        add.next = tail;
        add.prev = tail.prev;
        tail.prev = add;
    }
}
