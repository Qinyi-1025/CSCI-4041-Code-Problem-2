import java.util.ArrayList;
import java.util.List;

public class Course {
    private String name;
    private List<String> prerequisites;

    public Course(String name) {
        this.name = name;
        this.prerequisites = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<String> getPrerequisites() {
        return List.copyOf(prerequisites);
    }

    public void addPrerequisite(String prerequisite) {
        if (!prerequisites.contains(prerequisite)) {
            prerequisites.add(prerequisite);
        }
    }

    @Override
    public String toString() {
        return name + " = " + prerequisites;
    }
}