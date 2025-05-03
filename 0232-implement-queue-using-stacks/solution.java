class MyQueue {
    Stack<Integer> q1,q2;
    public MyQueue() {
        q1 = new Stack<>();
        q2 = new Stack<>();
    }
    
    public void push(int x) {
        // bring back the items from proper ordered q2
        while(!q2.isEmpty()){
            q1.push(q2.pop());
        }
        q1.push(x);

        // now add proper order back to q2
        while(!q1.isEmpty()){
            q2.push(q1.pop());
        }
    }
    
    public int pop() {
        if(empty()) return Integer.MIN_VALUE;
        return q2.pop();
    }
    
    public int peek() {
        if(empty()) return Integer.MIN_VALUE;
        return q2.peek();
    }
    
    public boolean empty() {
        return q2.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */

 // The Stack class extends Vector and provides additional functionality for stack operations, such as push, pop, peek, empty, and search. 
