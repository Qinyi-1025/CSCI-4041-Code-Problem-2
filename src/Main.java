import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException{
        System.out.println("Course Prerequisite Checker");

        for (String line : Files.readAllLines(Path.of("prerequisites.csv"))) {
            System.out.println(line);
        }
    }
}