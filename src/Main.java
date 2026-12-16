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
}