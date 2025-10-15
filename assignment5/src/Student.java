class Student extends Person {
    String course;

    Student(String name, int age, String course) {
        super(name, age);
        this.course = course;
    }

    // Overriding method
    @Override
    void activity() {
        System.out.println(name + " is studying " + course + ".");
    }

    void attendClass() {
        System.out.println(name + " is attending a class on " + course + ".");
    }
}