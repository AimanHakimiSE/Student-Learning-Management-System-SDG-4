public class Teacher extends User {
    private final String subject;

    public Teacher(String name, int id, String subject) {
        super(name, id);
        this.subject = subject;
    }

    @Override
    public String displayInfo() {
        return "Teacher: " + getName() + " | Subject: " + subject;
    }
}
