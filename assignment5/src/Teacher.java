public class Teacher extends Person {
    String subject;

    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    // Overriding method
    @Override
    void activity() {
        System.out.println(name + " is teaching " + subject + ".");
    }

    void assignHomework() {
        System.out.println(name + " assigned homework for " + subject + ".");
    }
}
