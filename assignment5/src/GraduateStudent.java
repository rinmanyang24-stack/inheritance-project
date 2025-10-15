public class GraduateStudent extends Student {
    String researchTopic;

    GraduateStudent(String name, int age, String course, String researchTopic) {
        super(name, age, course);
        this.researchTopic = researchTopic;
    }

    void doResearch() {
        System.out.println(name + " is conducting research on '" + researchTopic + "'.");
    }

    @Override
    void activity() {
        System.out.println(name + " is preparing a thesis on " + researchTopic + ".");
    }
}
