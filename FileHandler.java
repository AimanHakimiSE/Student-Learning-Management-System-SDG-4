import java.io.*;

public class FileHandler {

    public static void save() {
        try (FileWriter fw = new FileWriter("data.txt")) {

            for (User u : SystemManager.getUsers())
                fw.write(u.displayInfo() + "\n");

            for (Course c : SystemManager.getCourses())
                fw.write(c.toString() + "\n");

            for (Assignment a : SystemManager.getAssignments())
                fw.write(a.toString() + "\n");

        } catch (Exception e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }
}