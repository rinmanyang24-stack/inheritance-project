public class Main {
    public static void main(String[] args) {

        System.out.println("=== Single Inheritance (Student extends Person) ===");
        Student s1 = new Student("Alice", 20, "Computer Science");
        s1.introduce();
        s1.activity();       // Overridden method
        s1.attendClass();

        System.out.println("\n=== Multilevel Inheritance (GraduateStudent extends Student -> Person) ===");
        GraduateStudent gs1 = new GraduateStudent("Bob", 24, "Physics", "Quantum Mechanics");
        gs1.introduce();
        gs1.activity();      // Overridden method again
        gs1.doResearch();    // New method in GraduateStudent

        System.out.println("\n=== Hierarchical Inheritance (Teacher extends Person) ===");
        Teacher t1 = new Teacher("Dr. Smith", 45, "Mathematics");
        t1.introduce();
        t1.activity();       // Overridden method
        t1.assignHomework();
    }
}
