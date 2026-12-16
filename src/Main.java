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

        // Stores the courses DFS is currently exploring, in the order it reached them.
        // Removed when its recursive call finishes.
        List<String> currentPath = new ArrayList<>();

        // Stores courses whose prerequisites DFS has already finished exploring.
        // If DFS reaches one of these courses again, it can skip it.
        List<String> fullyChecked = new ArrayList<>();

        List<String> cycle = null;

        //Loop through the list until a cycle is found or no more course left.
        for (int i = 0; i < courses.size() && cycle == null; i++) {
            String courseName = courses.get(i).getName();

            //Only check the course when is not fully checked yet.
            if (!fullyChecked.contains(courseName)) {
                cycle = dfs(courses, courseName, currentPath, fullyChecked);
            }
        }

        if (cycle != null) {
            System.out.println("Circular prerequisite found: " + String.join(" → ", cycle));
        } else {
            System.out.println("No circular prerequisites found.");
        }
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

    //Return true if there is a cycle, false otherwised.
    private static List<String> dfs(List<Course> courses, String courseName, List<String> currentPath, List<String> fullyChecked) {
        int cycleStart = currentPath.indexOf(courseName);

        //cycleStart will be bigger than 0 if the course is in currenPath.
        if (cycleStart >= 0) {
            List<String> cycle = new ArrayList<>(
                    currentPath.subList(cycleStart, currentPath.size()));
            cycle.add(courseName);
            return cycle;
        }

        // Skip courses whose prerequisites have already been explored.
        if (fullyChecked.contains(courseName)) {
            return null;
        }

        // Add this course to the path before following its prerequisites.
        currentPath.add(courseName);

        Course course = findCourse(courses, courseName);
        if (course != null) {
            for (String prerequisite : course.getPrerequisites()) {
                List<String> cycle = dfs(courses, prerequisite, currentPath, fullyChecked);
                if (cycle != null) {
                    return cycle;
                }
            }
        }

        currentPath.remove(currentPath.size() - 1);
        fullyChecked.add(courseName);
        return null;
    }
}