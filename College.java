         //Method Overriding

class College {
    void department() {
        System.out.println("This is college department");
    }
}

class CSE extends College {
    void department() {
        System.out.println("This is CSE department");
    }
}

public class Main {
    public static void main(String[] args) {

        College c = new CSE();

        c.department();
    }
}