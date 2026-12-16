import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException{
        System.out.println("Course Prerequisite Checker");

        List<String> lines = Files.readAllLines(Path.of("prerequisites.csv"));
        ArrayList<Course> courses = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String[] columns = lines.get(i).split(",");
            String courseName = columns[0];
            String prerequisite = columns[1];

            //Returns the course in the list if the course is in the list
            Course course = findCourse(courses, courseName);

            //If course not in the list then add the course in
            if (course == null) {
                course = new Course(courseName);
                courses.add(course);
            }

            course.addPrerequisite(prerequisite);
        }

        //print all the courses out
        for (Course course : courses) {
            System.out.println(course);
        }

        // Stores the courses DFS is currently exploring, in the order it reached them.
        // Removed when its recursive call finishes.
        List<String> currentPath = new ArrayList<>();

        // Stores courses whose prerequisites DFS has already finished exploring.
        // If DFS reaches one of these courses again, it can skip it.
        List<String> fullyChecked = new ArrayList<>();

        boolean hasCycle = false;

        // Check courses until we find a cycle or reach the end of the list.
        for (int i = 0; i < courses.size() && !hasCycle; i++) {
            String courseName = courses.get(i).getName();

            // Run DFS only if this course hasn't been fully checked yet.
            if (!fullyChecked.contains(courseName)) {
                hasCycle = dfs(courses, courseName, currentPath, fullyChecked);
            }
        }

        System.out.println("Cycle detected: " + hasCycle);
    }

    //Check if the course is in the courses list
    private static Course findCourse(List<Course> courses, String name) {
        for (Course course : courses) {
            if (course.getName().equals(name)) {
                return course;
            }
        }

        return null;
    }

    //Return true if there is a cycle, false otherwised1
    private static boolean dfs(List<Course> courses, String courseName, List<String> currentPath, List<String> fullyChecked) {
        // Reaching a course already on the current path means we found a cycle.
        if (currentPath.contains(courseName)) {
            return true;
        }

        // Skip courses whose prerequisites have already been explored.
        if (fullyChecked.contains(courseName)) {
            return false;
        }

        // Add this course to the path before following its prerequisites.
        currentPath.add(courseName);

        Course course = findCourse(courses, courseName);
        if (course != null) {
            for (String prerequisite : course.getPrerequisites()) {
                // If a recursive call finds a cycle, pass true back to the caller.
                if (dfs(courses, prerequisite, currentPath, fullyChecked)) {
                    return true;
                }
            }
        }

        currentPath.remove(currentPath.size() - 1);
        fullyChecked.add(courseName);
        return false;
    }
}