class MyQueue {
    private Stack<Integer> stack1;
    private Stack<Integer> stack2;

    public MyQueue (){
        stack1 = new Stack<>();
        stack2 = new Stack<>();
    }

    public void push(int x){
        stack1.push(x);
    }

    public int pop(){
        if(stack2.isEmpty()){
            while(!stack1.isEmpty()){
                stack2.push(stack1.pop());
            }
        }
        return stack2.pop();
    }

    public int peek(){
        if(stack2.isEmpty()){
            while(!stack1.isEmpty()){
                stack2.push(stack1.pop());
            }
        }
        return stack2.peek();
    }

    public boolean empty(){
        return stack1.isEmpty() && stack2.isEmpty();
    }
}


// class MyQueue {
//     Stack<Integer> s1;
//     Stack<Integer> s2;

//     int start;

//     public MyQueue() {
//         s1 = new Stack<Integer>();
//         s2 = new Stack<Integer>();
//         start = -1;
//     }
    
//     public void push(int x) {
//         if(s1.isEmpty()){
//             start = x;
//         }
//         s1.push(x);
//     }
    
//     public int pop() {
//         if(!s2.isEmpty()){
//             return s2.pop();
//         }

//         while(!s1.isEmpty()){
//             s2.push(s1.pop());
//         }

//         return s2.pop();
//     }
    
//     public int peek() {
//         if(s2.isEmpty()){
//             return start;
//         }

//         return s2.peek();
//     }
    
//     public boolean empty() {
//         return s1.isEmpty() && s2.isEmpty();
//     }
// }

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */