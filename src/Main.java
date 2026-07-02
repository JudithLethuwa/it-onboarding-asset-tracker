import java.util.List;
import java.util.Scanner;

/**
 * IT Onboarding & Asset Tracker
 * A console CRUD application backed by SQLite, demonstrating JDBC,
 * SQL joins/aggregates, and clean separation between data access and UI logic.
 */
public class Main {

    private static final EmployeeDAO employeeDAO = new EmployeeDAO();
    private static final AssetDAO assetDAO = new AssetDAO();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Database.initialize();
        System.out.println("=== IT Onboarding & Asset Tracker ===");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addEmployee();
                case "2" -> listEmployees();
                case "3" -> addAsset();
                case "4" -> listAssets();
                case "5" -> assignAsset();
                case "6" -> returnAsset();
                case "7" -> updateOnboardingStatus();
                case "8" -> searchEmployees();
                case "9" -> assetDAO.printInventorySummary();
                case "0" -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option, try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("""
                \n--- Menu ---
                1. Add employee
                2. List all employees
                3. Add asset
                4. List all assets
                5. Assign asset to employee
                6. Return asset (unassign)
                7. Update employee onboarding status
                8. Search employees by name
                9. Inventory summary
                0. Exit
                """);
        System.out.print("Choose an option: ");
    }

    private static void addEmployee() {
        System.out.print("Full name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Department: ");
        String dept = scanner.nextLine().trim();
        System.out.print("Start date (YYYY-MM-DD): ");
        String date = scanner.nextLine().trim();

        int id = employeeDAO.addEmployee(name, dept, date);
        if (id > 0) {
            System.out.println("Employee added with ID " + id);
        } else {
            System.out.println("Failed to add employee.");
        }
    }

    private static void listEmployees() {
        List<Employee> employees = employeeDAO.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        employees.forEach(System.out::println);
    }

    private static void addAsset() {
        System.out.print("Asset tag (e.g. LAP-001): ");
        String tag = scanner.nextLine().trim();
        System.out.print("Asset type (Laptop, Monitor, Phone...): ");
        String type = scanner.nextLine().trim();

        int id = assetDAO.addAsset(tag, type);
        if (id > 0) {
            System.out.println("Asset added with ID " + id);
        } else {
            System.out.println("Failed to add asset (tag may already exist).");
        }
    }

    private static void listAssets() {
        List<Asset> assets = assetDAO.getAllAssets();
        if (assets.isEmpty()) {
            System.out.println("No assets found.");
            return;
        }
        assets.forEach(System.out::println);
    }

    private static void assignAsset() {
        System.out.print("Asset ID: ");
        int assetId = readInt();
        System.out.print("Employee ID: ");
        int empId = readInt();

        Employee emp = employeeDAO.getEmployeeById(empId);
        if (emp == null) {
            System.out.println("No employee with that ID.");
            return;
        }

        boolean success = assetDAO.assignAssetToEmployee(assetId, empId);
        System.out.println(success ? "Asset assigned." : "Failed to assign asset.");
    }

    private static void returnAsset() {
        System.out.print("Asset ID to return: ");
        int assetId = readInt();
        boolean success = assetDAO.returnAsset(assetId);
        System.out.println(success ? "Asset returned to stock." : "Failed to return asset.");
    }

    private static void updateOnboardingStatus() {
        System.out.print("Employee ID: ");
        int empId = readInt();
        System.out.print("New status (Pending, In Progress, Completed): ");
        String status = scanner.nextLine().trim();

        boolean success = employeeDAO.updateOnboardingStatus(empId, status);
        System.out.println(success ? "Status updated." : "Failed to update status.");
    }

    private static void searchEmployees() {
        System.out.print("Search by name keyword: ");
        String keyword = scanner.nextLine().trim();
        List<Employee> results = employeeDAO.searchByName(keyword);
        if (results.isEmpty()) {
            System.out.println("No matches found.");
            return;
        }
        results.forEach(System.out::println);
    }

    private static int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number, defaulting to -1.");
            return -1;
        }
    }
}
