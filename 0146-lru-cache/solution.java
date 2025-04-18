// class Node {
//     int key;
//     int value;
//     Node prev;
//     Node next;
//     public Node(int key, int value){
//         this.key = key;
//         this.value = value;
//         prev = null;
//         next = null;
//     }
// }

// class LRUCache {
//     private HashMap<Integer,Node> cache;
//     private Node head;
//     private int capacity =-1;
//     public LRUCache(int capacity) {
//         cache = new HashMap<>();
//         this.capacity = capacity;
//     }
    
//     public int get(int key) {
//         // if not there return -1 else return number
//         if(cache.containsKey(key)){
//             Node ans = cache.get(key);
//             removeNode(ans);
//             addHead(ans);
//             return ans.value;
//         }
//         return -1;
//     }
    
//     public void put(int key, int value) {
//         // check if the key is already there
//         if(cache.containsKey(key)){
//             // change the value of that key as well update the dll
//             // remove that value from dll then add it at front return that back to hashmap
//             Node node = cache.get(key);
//             node.value = value;
//             removeNode(node);
//             addHead(node);
//             cache.put(key,node);
//         }
//         // some times might need to change the value remove it if access thats why use node
//         else{
//             // if capacity == hashsize() then remove the tail node and the key in map
//             if(capacity == cache.size()){
//                 // remove from both linked list and map
//                 cache.remove(tail.key);
//                 removeNode(tail);
//             }
//             Node newNode = new Node(key, value);
//             addHead(newNode);
//             cache.put(key, newNode);
//         }

//     }
// }
class Node {
    int key, value;
    Node prev, next;
    public Node(int key, int value){
        this.key = key;
        this.value = value;
    }
}

class LRUCache {
    private HashMap<Integer, Node> cache;
    private int capacity;
    Node head,tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>();

        // Dummy head and tail
        head = new Node(-1,-1);
        tail = new Node(-1,-1);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        //already present
        if(cache.containsKey(key)){
            Node node = cache.get(key);
            removeNode(node);
            addHead(node);
            return node.value;
        }
        return -1;
    }

    public void put(int key, int value) {
      // if already present change the value
        if(cache.containsKey(key)){
            Node tempNode = cache.get(key);
            removeNode(tempNode);
            tempNode.value = value;
            addHead(tempNode);
        }
        else {
            if(capacity == cache.size()){
                cache.remove(tail.prev.key);
                removeNode(tail.prev); // last one is dummy
            }
            Node newNode = new Node(key,value);
            addHead(newNode);
            cache.put(key,newNode);
        }
    }

    private void addHead(Node node) {
       node.next = head.next;
       head.next.prev = node;

       head.next = node;
       node.prev = head;
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}

// /**
//  * Your LRUCache object will be instantiated and called as such:
//  * LRUCache obj = new LRUCache(capacity);
//  * int param_1 = obj.get(key);
//  * obj.put(key,value);
//  */
