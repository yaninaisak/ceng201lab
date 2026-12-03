public class StudentDemo {
    public static void main(String[] args){
        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();
        //creating students
        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);
        //adding students to the list
        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);
        //adding students to the queue
        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);
        //dsiplaying waiting time
        waitingQueue.display();
        System.out.println("\n--- Grading Assignments ---");
        //grading first three students
        Student student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 80);
        System.out.println(student.name + " graded: 80");
        student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 95);
        System.out.println(student.name + " graded: 95");
        student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 65);
        System.out.println(student.name + " graded: 65");
        //displaying remaining queue
        waitingQueue.display();
        //searching for a student
        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if(found != null){
            System.out.println("Student found: " + found);
        }
        //selecting a student
        System.out.println("\n--- Delete Student ---");
        if(studentList.delete(24444005)){
            System.out.println("Student 24444005 deleted successfully.");
        }
        //displaying all records
        studentList.displayForward();
        //sorting student
        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();
    }
}
/*
Part D - Complete the table with the correct time complexity
Data Structure Type       Operation                  Best Case    Worst Case
Queue                     Enqueue (with rear)         O(1)         O(1)
Queue                     Dequeue                     O(1)         O(1)
Doubly Linked List        Insert at end (with tail)   O(1)         O(1)
Doubly Linked List        Search by ID                O(1)         O(n)
Doubly Linked List        Delete by ID                O(1)         O(n)
Selection Sort            Sorting                     O(n^2)       O(n^2)
Insertion Sort            Sorting                     O(n)         O(n^2)
Why do the sorting algorithms have different complexities?
Selection Sort:
O(n^2) in all cases.
Insertion Sort:
Best case: O(n)
*/