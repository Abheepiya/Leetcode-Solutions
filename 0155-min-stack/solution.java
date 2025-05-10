class Node {
    int data;
    int min;
    Node next;
    public Node(int data,int min){
        this.data=data;
        this.min = min;
        this.next=null;
    }
}
class MinStack {
    private int min;
    Node stack;
    public MinStack() {
        min = Integer.MAX_VALUE;
        this.stack = null;
    }
    
    public void push(int val) {
        if (stack == null) {
            stack = new Node(val, val);
        } else {
            int newMin = Math.min(val, stack.min);
            Node newNode = new Node(val, newMin);
            newNode.next = stack;
            stack = newNode;
        }
    }
    
    public void pop() {
        if(isEmpty()) return;
        stack = stack.next;
        // next min how do you calculate : ArrayList and sort
    }
    
    public int top() {
        if(isEmpty()) return Integer.MIN_VALUE;
        return stack.data;
    }
    
    public int getMin() {
        if(isEmpty()) return Integer.MAX_VALUE;
        return stack.min;
    }
    private boolean isEmpty(){
        return stack==null;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
