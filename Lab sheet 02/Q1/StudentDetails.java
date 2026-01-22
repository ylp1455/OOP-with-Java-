public class StudentDetails {
    int id;
    String name;
    
    StudentDetails() {
        id = 101;
        name = "John";
    }
    
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
    
    public static void main(String[] args) {
        StudentDetails student = new StudentDetails();
        student.display();
    }
}
