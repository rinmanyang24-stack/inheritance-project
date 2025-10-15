public class GraduateStudent extends Student {
    String researchTopic;

    GraduateStudent(String name, int age, String course, String researchTopic) {
        super(name, age, course);
        this.researchTopic = researchTopic;
    }
}
