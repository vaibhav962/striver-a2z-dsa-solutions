package stackAndQueue;

// Stack Implementation using an Array
public class StackArr {
    int[] S;
    int top;

    public StackArr(int x){
        top = -1;
        S = new int[x];
    }

    public void push(int value){
        if(isFull()) {
            System.out.println("Stack overflow!! " + value + " cannot be added.");
        }
        else {
            S[++top] = value;
        }
    }

    public int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        else{
            return S[top--];
        }
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        else
            return S[top];
    }

    public void display(){
        if(isEmpty()) {
            System.out.println("Stack is Empty");
        }
        else{
            System.out.print("[");
            for(int i = 0; i <= top; i++){
                if(top != i)
                    System.out.print(S[i] + ", ");
                else
                    System.out.print(S[i] + "]");
            }
            System.out.println();
        }
    }

    public boolean isEmpty(){
        return top == -1;
    }

    public boolean isFull(){
        return top == S.length - 1;
    }

    public int size() {
        return top + 1;
    }
}
