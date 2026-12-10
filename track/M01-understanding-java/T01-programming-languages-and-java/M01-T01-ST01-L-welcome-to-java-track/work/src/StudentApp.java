class StudentD {
    String name;
    int age;
    double height;

    void study() {
        System.out.println("Studying");
    }

    void sleep() {
        System.out.println("Sleeping");
    }

}

public class StudentApp {
    public static void main(String[] args) {
        StudentD s1 = new StudentD();
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.height);
    }
}