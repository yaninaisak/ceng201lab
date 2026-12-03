public class StudentQueue {
    class Node{
        Student data;
        Node next;
        Node (Student data){
            this.data = data;
        }
    }
    Node front;
    Node rear;
    //checking if queue is empty
    public boolean isEmpty(){
        return front == null;
    }
    //adding a student to the queue
    public void enqueue(Student s){
        Node newNode = new Node(s);
        if(isEmpty()){
            front = newNode;
            rear = newNode;
        } else{
            rear.next = newNode;
            rear = newNode;
        }
    }
    //removing the first student
    public Student dequeue(){
        if(isEmpty()){
            return null;
        }
        Student student = front.data;
        front = front.next;
        if(front == null){
            rear = null;
        }
        return student;
    }
    //displaying waiting students
    public void display(){
        Node current = front;
        System.out.println("\nWaiting Queue:");
        if(isEmpty()){
            System.out.println("No students are waiting.");
            return;
        }
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
}
