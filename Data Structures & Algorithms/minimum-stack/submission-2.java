class MinStack {
    int min = 0;
    Stack<Integer> stack;
    Stack<Integer> mins;

    public MinStack() {
        stack = new Stack<>();
        mins = new Stack<>();
    }
    
    public void push(int val) {
        if (stack.empty()) {
            min = val;
            mins.push(min);
            stack.push(val);
        } else if (val < min) {
            min = val;
            mins.push(min);
            stack.push(val);
        } else {
            mins.push(mins.peek());
            stack.push(val);
        }
            
    }
    
    public void pop() {
        stack.pop();
        mins.pop();
    }
    
    public int top() {
        System.out.println(mins.peek());
        return stack.peek();
    }
    
    public int getMin() {
        return mins.peek();
    }
}
