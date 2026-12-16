import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException{
        System.out.println("Course Prerequisite Checker");

        List<String> lines = Files.readAllLines(Path.of("prerequisites.csv"));

        for (int i = 1; i < lines.size(); i++) {
            String[] columns = lines.get(i).split(",");
            String course = columns[0];
            String prerequisite = columns[1];

            System.out.println(course + " requires " + prerequisite);
        }
    }
}