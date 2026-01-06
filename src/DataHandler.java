import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataHandler {
    private static final String JOBS_FILE = "jobs.txt";

    // Save jobs to file
    public static void saveJobs(List<Job> jobs) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(JOBS_FILE))) {
            oos.writeObject(jobs);
        } catch (IOException e) {
            System.out.println("Error saving jobs: " + e.getMessage());
        }
    }

    // Load jobs from file
    public static List<Job> loadJobs() {
        File file = new File(JOBS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(JOBS_FILE))) {
            return (List<Job>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading jobs: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
