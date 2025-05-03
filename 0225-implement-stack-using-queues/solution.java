class MyStack {
    // push to one then pop left things andpush from right
    Queue<Integer> stack;
    public MyStack() {
        stack = new LinkedList<>();
    }
    
    public void push(int x) {
        // when pushing remove all left side things
        stack.offer(x);
        for(int i=0;i<stack.size()-1;i++){
            stack.offer(stack.poll());
        }
    }
    
    public int pop() {
        if(empty()) return Integer.MIN_VALUE;
       
        return stack.poll();
    }
    
    public int top() {
        if(empty()) return Integer.MIN_VALUE;
        return stack.peek();
    }
    
    public boolean empty() {
        return stack.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */

 /*

     add(element): Adds an element to the rear of the queue. If the queue is full, it throws an exception.
    offer(element): Adds an element to the rear of the queue. If the queue is full, it returns false.
    remove(): Removes and returns the element at the front of the queue. If the queue is empty, it throws an exception.
    poll(): Removes and returns the element at the front of the queue. If the queue is empty, it returns null.
    element(): Returns the element at the front of the queue without removing it. If the queue is empty, it throws an exception.
    peek(): Returns the element at the front of the queue without removing it. If the queue is empty, it returns null.

    */
