import java.util.ArrayList;

public class SystemManager {

    private static final ArrayList<User> users = new ArrayList<>();
    private static final ArrayList<Course> courses = new ArrayList<>();
    private static final ArrayList<Assignment> assignments = new ArrayList<>();

    public static void addUser(User u) { users.add(u); }
    public static void addCourse(Course c) { courses.add(c); }
    public static void addAssignment(Assignment a) { assignments.add(a); }

    public static ArrayList<User> getUsers() { return users; }
    public static ArrayList<Course> getCourses() { return courses; }
    public static ArrayList<Assignment> getAssignments() { return assignments; }

    public static String viewAllData() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'viewAllData'");
    }
}