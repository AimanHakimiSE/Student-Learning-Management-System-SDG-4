public class Student extends User {
    private final String course;

    public Student(String name, int id, String course) {
        super(name, id);
        this.course = course;
    }

    @Override
    public String displayInfo() {
        return "Student: " + getName() + " | Course: " + course;
    }
}