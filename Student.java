public class Student {
    //student attributes
    int studentId;
    String name;
    int grade;
    public Student(int studentId, String name, int grade){
        //storing student information
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }
    //returning student information
    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}
