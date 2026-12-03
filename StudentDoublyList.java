public class StudentDoublyList {
    class Node{
        Student data;
            Node next;
            Node prev;
            Node(Student data){
                this.data = data;
            }
    }
    Node head;
    Node tail;
    //adding a student to the end
    public void insertEnd(Student student){
        Node newNode = new Node(student);
        if(head == null){
            head = newNode;
            tail = newNode;
        } else{
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }
    //searching for a student
    public Student search(int studentId){
        Node current = head;
        while(current != null){
            if(current.data.studentId == studentId){
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    //updating student grade
    public boolean updateGrade(int studentId, int newGrade){
        Student student = search(studentId);
        if(student != null){
            student.grade = newGrade;
            return true;
        }
        return false;
    }
    //deleting a student
    public boolean delete(int studentId){
        Node current = head;
        while(current != null){
            if(current.data.studentId == studentId){
                if(current == head){
                    head = current.next;
                } else{
                    current.prev.next = current.next;
                }
                if(current == tail){
                    tail = current.prev;
                } else{
                    current.next.prev = current.prev;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }
    //displaying students
    public void displayForward(){
        Node current = head;
        System.out.println("\nStudent Records(Forward): ");
        while (current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
    //selection sort
    public void selectionSort(){
        Node current = head;
        while(current != null){
            Node min = current;
            Node temp = current.next;
            //finding minimum grade
            while (temp != null){
                if(temp.data.grade < min.data.grade){
                    min = temp;
                }
                temp = temp.next;
            }
            //swaping students
            Student student = current.data;
            current.data = min.data;
            min.data = student;
            current = current.next;
        }
    }
    //insertion sort
    public void insertionSort(){
        if(head == null){
            return;
        }
        Node current = head.next;
        while(current != null){
            Node temp = current;
            //comparing grades and swapping students
            while(temp.prev != null && temp.data.grade < temp.prev.data.grade){
                Student student = temp.data;
                temp.data = temp.prev.data;
                temp.prev.data = student;
                temp = temp.prev;
            }
            current = current.next;
        }
    }
}
