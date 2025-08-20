class Node {
    int val;
    Node next; 
    Node(int val){
        this.val = val;
        this.next = null;
    }
}

class MyLinkedList {
    Node head;
    private int length;
    public MyLinkedList() {
        head = null;
        length = 0;
    }
    
    public int get(int index) {
        if(index<0 || index>=length) return -1;
        Node temp = head;
        for(int i = 0; i<index; i++){
            temp = temp.next;
        }
        return temp.val;
    }
    
    public void addAtHead(int val) {
       Node newNode = new Node(val);
       newNode.next = head;
       head = newNode;
       length++;
    }
    
    public void addAtTail(int val) {
        Node newNode = new Node(val);
        if(head == null){
            head = newNode;
        } else {
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;
        }
        length++;
    }
    
    public void addAtIndex(int index, int val) {
        // if index<0 or index>len then cant add
        if(index<0 || index>length) return;
        else if (index == 0) {
            // if index  0 add at first
            addAtHead(val);
        } else if (index == length) {
            // if index is at len then add at last
            addAtTail(val);
        } else {
            // add before the specified index
            Node newNode = new Node(val);
            Node temp = head;
            // stop at index-1
            for(int i = 0; i < index-1; i++){
                temp = temp.next;
            }
            newNode.next = temp.next;
            temp.next = newNode;
            length++;
        }
    }
    
    public void deleteAtIndex(int index) {
      // if index<0 or index>=len cant delete
      if(length == 0 || index < 0 || index >= length) return;
      else if(index == 0){
        head = head.next;
      } else {
            Node temp = head;
            // delete the node at index so prev index should point to next next
            for(int i = 0; i < index - 1; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
      }
      length--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */
