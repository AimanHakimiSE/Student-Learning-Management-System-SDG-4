public class Course {
    private final String name;
    private final String teacher;

    public Course(String name, String teacher) {
        this.name = name;
        this.teacher = teacher;
    }

    @Override
    public String toString() {
        return name + " (Teacher: " + teacher + ")";
    }
}
