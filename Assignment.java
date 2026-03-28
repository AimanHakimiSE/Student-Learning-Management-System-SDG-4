public class Assignment {
    private final String title;
    private final String deadline;

    public Assignment(String title, String deadline) {
        this.title = title;
        this.deadline = deadline;
    }

    @Override
    public String toString() {
        return title + " (Deadline: " + deadline + ")";
    }
}