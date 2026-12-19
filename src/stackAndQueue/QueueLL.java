package stackAndQueue;

public class QueueLL {
    class Node{
        private int value;
        private Node next;

        public Node(){
            value = 0;
            next = null;
        }

        public Node(int v, Node xt){
            value = v;
            next = xt;
        }
    }
    private Node front;
    private Node rear;
    private int size = 0;

    public QueueLL(){
        front = null;
        rear = null;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public void enqueue(int i){
        if(isEmpty()) {
            front = new Node(i, front);
            rear = front;
            size++;
            return;
        }
        rear.next = new Node(i, null);
        rear = rear.next;
        size++;
    }

    public int dequeue(){
        if(isEmpty()) {
            System.out.println("Queue is empty!");
            return -0;
        }
        int element = front.value;
        front = front.next;
        size--;
        return element;
    }

    public void display(){
        if(isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }
        Node t = front;
        System.out.print("front -> ");
        while(t.next != null){
            System.out.print(t.value + " -> ");
            t = t.next;
        }
        System.out.println(t.value);
    }

    public int front(){
        if(isEmpty()) {
            System.out.println("Queue is empty!");
            return -0;
        }
        return front.value;
    }

    public int size(){
        return size;
    }
}
