         //Method Overloading
         
         
class Student {

    void details() {
        System.out.println("Student details");
    }

    void details(String name) {
        System.out.println("Student name: " + name);
    }

}

public class Main {
    public static void main(String[] args) {

        Student s = new Student();

        s.details();
        s.details("Maran");

    }
}