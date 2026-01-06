import java.io.Serializable;

public class Job implements Serializable {
    private int id;
    private String companyName;
    private String role;
    private String applicationDate;
    private String status; // Applied, Interview, Offer, Rejected

    public Job(int id, String companyName, String role, String applicationDate, String status) {
        this.id = id;
        this.companyName = companyName;
        this.role = role;
        this.applicationDate = applicationDate;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getCompanyName() { return companyName; }
    public String getRole() { return role; }
    public String getApplicationDate() { return applicationDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return id + ". " + companyName + " - " + role + " | Date: " + applicationDate + " | Status: " + status;
    }
}
