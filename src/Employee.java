public class Employee {
    private int id;
    private String fullName;
    private String department;
    private String startDate;
    private String onboardingStatus;

    public Employee(int id, String fullName, String department, String startDate, String onboardingStatus) {
        this.id = id;
        this.fullName = fullName;
        this.department = department;
        this.startDate = startDate;
        this.onboardingStatus = onboardingStatus;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getDepartment() { return department; }
    public String getStartDate() { return startDate; }
    public String getOnboardingStatus() { return onboardingStatus; }

    @Override
    public String toString() {
        return String.format("[%d] %-20s | %-15s | Starts: %-12s | Status: %s",
                id, fullName, department, startDate, onboardingStatus);
    }
}
