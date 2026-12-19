package stackAndQueue;

public class StackLL {
    class Node{
        private int value;
        private Node next;

        public Node(){
            value = 0;
            next = null;
        }

        public Node(int i, Node xt){
            value = i;
            next = xt;
        }

        public int getValue(){
            return value;
        }
    }
    private Node top;
    private int size = 0;

    public StackLL(){
        top = null;
    }

    public boolean isEmpty(){
        return top == null;
    }

    public void push(int i){
        top = new Node(i, top);
        size++;
    }

    public int pop(){
        if(isEmpty()) {
            System.out.println("Stack is empty!");
            return -0;
        }
        int temp = top.value;
        top = top.next;
        size--;
        return temp;
    }

    public int peek(){
        if(isEmpty()) {
            System.out.println("Stack is empty!");
            return -0;
        }
        return top.value;
    }

    public int size(){
        return size;
    }

    public void display(){
        if(isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }
        Node t = top;
        System.out.print("top -> ");
        while(t.next != null){
            System.out.print(t.value + " -> ");
            t = t.next;
        }
        System.out.println(t.value);
    }
}
