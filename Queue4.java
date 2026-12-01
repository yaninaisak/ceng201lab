public class Queue4 {
    private Node4 front;
    private Node4 rear;
    public Queue4(){
        front = null;
        rear = null;
    }
    //adding a new node
    public void enqueue(int value){
        Node4 newNode = new Node4(value);
        if(isEmpty()){
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }
    //removing the first node
    public int dequeue(){
        if(isEmpty()){
            return -1;
        }
        int value = front.data;
        front = front.next;
        if(front == null){
            rear = null;
        }
        return value;
    }
    //cheking if queue is empty
    public boolean isEmpty(){
        return front == null;
    }
    //displaying the queue
    public void display(){
        if(isEmpty()){
            System.out.println("Empty");
            return;
        }
        Node4 current = front;
        while(current != null){
            System.out.print(current.data);
            if(current.next != null){
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
}
