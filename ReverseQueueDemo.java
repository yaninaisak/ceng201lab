public class ReverseQueueDemo {
    public static void reverseQueue(Queue4 queue1, Queue4 queue2){
        //base case
        if(queue1.isEmpty()){
            return;
        }
        //removing the first element
        int value = queue1.dequeue();
        //recursive call
        reverseQueue(queue1, queue2);
        //adding value to queue2
        queue2.enqueue(value);

    }
    public static void main(String[] args){
        Queue4 queue1 = new Queue4();
        Queue4 queue2 = new Queue4();
        //adding values
        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);
        System.out.println("Original Queue:");
        queue1.display();
        //reversing the queue
        reverseQueue(queue1, queue2);
        System.out.println("\nReversed Queue:");
        queue2.display();
    }
}
/*
Question 1:
What would happen if we placed queue2.enqueue(value) before the recursive call?
Answer:
The queue would not be reversed and the elements would stay in the same order.
Question 2:
What is the time complexity?
Answer:
O(n), because we visit each element once.
*/
