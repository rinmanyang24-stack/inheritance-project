class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void introduce() {
        System.out.println("Hello, I am " + name + ", and I am " + age + " years old.");
    }

    void activity() {
        System.out.println(name + " is doing some general activity.");
    }
}