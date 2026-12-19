package stackAndQueue;

// Queue Implementation using an Array
public class QueueArr {
    int[] Q;
    int front;
    int rear;
    int size = 0; //current size
    int maxSize;

    public QueueArr(int x){
        front = -1;
        rear = -1;
        Q = new int[x];
        maxSize = x;
    }

    public void enqueue(int value){
        if(isFull()) {
            System.out.println("Queue is Full!! " + value + " cannot be added.");
            return;
        }

        if(isEmpty()){
            front++;
            rear++;
        }
        else{
            rear = (rear + 1) % maxSize;
        }

        Q[rear] = value;
        size++;

    }

    public int dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }

        int element = Q[front];
        if(size == 1){
            front = rear = -1;
        }
        else{
            front = (front + 1) % maxSize;
        }
        size--;
        return element;
    }

    public int front(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }

        return Q[front];
    }

    public void display(){
        if(isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }
        System.out.print("[");
        int i = front;
        while (true) {
            System.out.print(Q[i]);
            if (i == rear) break;
            System.out.print(", ");
            i = (i + 1) % maxSize;
        }
        System.out.println("]");
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public boolean isFull(){
        return size == maxSize;
    }
}
