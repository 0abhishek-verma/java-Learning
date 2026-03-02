public class Dstack {
    private int capacity;
    private int top;
    private int[] stack;

    public Dstack(int capacity){
        this.capacity=capacity;
        this.stack = new int[capacity];
        this.top=-1;
    }
    private void resize(){
        capacity*=2;
        int[] newStack = new int[capacity];
        for(int i=0;i<=top;i++){
            newStack[i]=stack[i];
        }
        stack=newStack; 

    }
    public void push(int value){
        if(isFull()){
            resize();
        }
        stack[++top]=value;
    }

    private void shrink(){
        if(top+1<=capacity/4){
            capacity/=2;
        int[] newStack = new int[capacity];
        for(int i=0;i<=top;i++){
            newStack[i]=stack[i];
        }
        stack=newStack;
        }

    }
    public int pop(){
        if(isEmpty()){
            System.out.println("Stack underflow");
            return -1;
        }
        int value = stack[top--];
        shrink();
        return value;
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
        Dstack stack = new Dstack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(30);
        stack.push(300);
        System.out.println("Top element: " + stack.peek());
        // System.out.println("Popped element: " + stack.pop());
        System.out.println("Top element after pop: " + stack.peek());
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        System.out.println("Size of stack: " + stack.size());
    }
}
