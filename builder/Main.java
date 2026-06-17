package builder;

public class Main {
    static void main() {
        Student student = Student.getBuilder().
                setName("Aman").
                setAddress("indiranagar, India").
                setAge(20).
                setContact("999999999").
                Build();
        System.out.println(student);
    }
}
