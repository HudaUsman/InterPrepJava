import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Job> jobs;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        jobs = DataHandler.loadJobs();
        int choice;

        do {
            System.out.println("\n--- Job & Interview Tracker ---");
            System.out.println("1. Add Job Application");
            System.out.println("2. View All Jobs");
            System.out.println("3. Update Job Status");
            System.out.println("4. Delete Job");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 : addJob();
                case 2 : viewJobs();
                case 3 : updateJobStatus();
                case 4 : deleteJob();
                case 5 : {
                    DataHandler.saveJobs(jobs);
                    System.out.println("Exiting... Jobs saved.");
                }
                default : System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }

    private static void addJob() {
        System.out.print("Enter Company Name: ");
        String company = scanner.nextLine();
        System.out.print("Enter Role: ");
        String role = scanner.nextLine();
        System.out.print("Enter Application Date (dd-mm-yyyy): ");
        String date = scanner.nextLine();
        String status = "Applied";
        int id = jobs.size() + 1;

        Job job = new Job(id, company, role, date, status);
        jobs.add(job);
        DataHandler.saveJobs(jobs);
        System.out.println("Job added successfully!");
    }

    private static void viewJobs() {
        if (jobs.isEmpty()) {
            System.out.println("No jobs found.");
            return;
        }
        System.out.println("\n--- All Jobs ---");
        for (Job job : jobs) {
            System.out.println(job);
        }
    }

    private static void updateJobStatus() {
        viewJobs();
        if (jobs.isEmpty()) return;

        System.out.print("Enter Job ID to update status: ");
        int id = Integer.parseInt(scanner.nextLine());
        Job jobToUpdate = null;

        for (Job job : jobs) {
            if (job.getId() == id) {
                jobToUpdate = job;
                break;
            }
        }

        if (jobToUpdate == null) {
            System.out.println("Job ID not found!");
            return;
        }

        System.out.print("Enter new status (Applied/Interview/Offer/Rejected): ");
        String newStatus = scanner.nextLine();
        jobToUpdate.setStatus(newStatus);
        DataHandler.saveJobs(jobs);
        System.out.println("Job status updated!");
    }

    private static void deleteJob() {
        viewJobs();
        if (jobs.isEmpty()) return;

        System.out.print("Enter Job ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        jobs.removeIf(job -> job.getId() == id);
        // Reassign IDs
        for (int i = 0; i < jobs.size(); i++) {
            jobs.get(i).setStatus(jobs.get(i).getStatus());
        }
        DataHandler.saveJobs(jobs);
        System.out.println("Job deleted successfully!");
    }
}
