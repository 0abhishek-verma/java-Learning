public class Stack {
    private int capacity;
    private int top;
    private int[] stack;

    public Stack(int capacity){
        this.capacity=capacity;
        this.stack = new int[capacity];
        this.top=-1;
    }

    public void push(int value){
        if(isFull()){
            System.out.println("Stack overflow");
            return;
        }
        stack[++top]=value;
    }
    public int pop(){
        if(isEmpty()){
            System.out.println("Stack underflow");
            return -1;
        }
        return stack[top--];
    }

    public int peek(){
        if(top==-1){
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }
    public boolean isEmpty(){
        return top==-1;
    }
    public boolean isFull(){
        return top==capacity-1;
    }
    public int size(){
        return top+1;
    }

    public static void main(String[] args) {
        Stack stack = new Stack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Top element: " + stack.peek());
        // System.out.println("Popped element: " + stack.pop());
        System.out.println("Top element after pop: " + stack.peek());
        System.out.println("Size of stack: " + stack.size());
    }
}
