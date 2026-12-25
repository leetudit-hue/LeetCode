class MinStack {
    Stack<Integer>st = new Stack<>();
    Stack<Integer>minStack = new Stack<>();
    public MinStack() {
        // constructor
    }
    
    public void push(int value) {
        if(st.isEmpty()){
            st.push(value);
            minStack.push(value);
        }
        else{
            if(minStack.peek() < value){
                minStack.push(minStack.peek());
            }
            else{
                minStack.push(value);
            }
            st.push(value);
        }
    }
    
    public void pop() {
        st.pop();
        minStack.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */