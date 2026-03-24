import auth.AuthService;
import auth.Role;
import model.*;
import observer.Observer;

import java.util.*;

public class Main {
    private static final List<String> DEPARTMENTS = Arrays.asList(
        "IT", "Medical", "Electrical", "Civil", "Plumbing", "Housekeeping"
    );
    private static final List<String> CATEGORIES = Arrays.asList(
        "Civil and Infra Related", "Plumbing Issues", "Water Leakages",
        "Electricity Related", "Air Conditioner Repair", "Air Ducts Related Repairs",
        "RO Water Purifier Repair", "Water Cooler Maintenance", "Internet Related", "Other"
    );

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AuthService authService = new AuthService();

        // 1. Build department hierarchy + lookup map
        Department root = new Department("LNMIIT");
        Map<String, Department> departmentMap = new HashMap<>();
        for (String deptName : DEPARTMENTS) {
            Department dept = new Department(deptName);
            root.add(dept);
            departmentMap.put(deptName, dept);
        }

        // 2. Tie each bearer‐username (lowercase) to its department
        Map<String, String> bearerDeptMap = Map.of(
            "it",          "IT",
            "medical",     "Medical",
            "electrician", "Electrical",
            "civil",       "Civil",
            "plumber",     "Plumbing",
            "housekeeper","Housekeeping"
        );

        // 3. Prepare users for observing complaint updates
        Map<String, model.User> userMap = new HashMap<>();
        for (String name : List.of("Ansh", "Ayush", "Miten", "Romit", "Arpit", "Ram", "Shyam", "Parth")) {
            userMap.put(name.toLowerCase(), new model.User(name, name.toLowerCase()));
        }

        // 4. Load sample complaints and register observers
        List<Complaint> allComplaints = new ArrayList<>();
        for (Complaint c : DataLoader.loadSampleComplaints(departmentMap)) {
            allComplaints.add(c);
            model.User u = userMap.get(c.getUser());
            if (u != null) c.addObserver(u);
        }

        // 5. Main login loop
        while (true) {
            System.out.println("=== LNMIIT Grievance Management Portal ===");
            System.out.print("Username: ");
            String username = scanner.nextLine().trim().toLowerCase();
            System.out.print("Password: ");
            String password = scanner.nextLine().trim();

            Role role = authService.authenticate(username, password);
            if (role == null) {
                System.out.println("Invalid credentials. Try again.\n");
                continue;
            }

            switch (role) {
                case USER ->
                    userMenu(scanner, username, allComplaints, departmentMap, userMap);
                case OFFICE_BEARER ->
                    bearerMenu(scanner, username, departmentMap, bearerDeptMap);
                case ADMIN -> {
                    System.out.println("Welcome, Admin");
                    Admin.getInstance(root).monitorComplaints();
                }
            }
        }
    }

    private static void userMenu(Scanner sc,
                                 String username,
                                 List<Complaint> complaints,
                                 Map<String, Department> departmentMap,
                                 Map<String, model.User> userMap) {
        System.out.println("Welcome, " + username + " (User)");
        while (true) {
            System.out.println("\n1. View My Complaints");
            System.out.println("2. File New Complaint");
            System.out.println("3. Logout");
            System.out.print("Choose: ");

            switch (sc.nextLine()) {
                case "1" -> {
                    int id = 1;
                    boolean found = false;
                    for (Complaint c : complaints) {
                        if (c.getUser().equals(username)) {
                            System.out.println("Complaint ID: " + id);
                            c.showDetails();
                            found = true;
                        }
                        id++;
                    }
                    if (!found) {
                        System.out.println("No complaints found.");
                    }
                }
                case "2" -> {
                    // Department selection
                    System.out.println("Select Department:");
                    for (int i = 0; i < DEPARTMENTS.size(); i++) {
                        System.out.printf("%d. %s\n", i + 1, DEPARTMENTS.get(i));
                    }
                    int dIdx = Integer.parseInt(sc.nextLine()) - 1;
                    String dept = DEPARTMENTS.get(dIdx);

                    // Category selection
                    System.out.println("Select Category:");
                    for (int i = 0; i < CATEGORIES.size(); i++) {
                        System.out.printf("%d. %s\n", i + 1, CATEGORIES.get(i));
                    }
                    int cIdx = Integer.parseInt(sc.nextLine()) - 1;
                    String cat = CATEGORIES.get(cIdx);

                    // Priority & description
                    System.out.print("Priority (1-high,2-med,3-low): ");
                    int pr = Integer.parseInt(sc.nextLine());
                    System.out.print("Description: ");
                    String desc = sc.nextLine();

                    // Create and register
                    Complaint c = ComplaintFactory.createComplaint(desc, cat, dept, username, pr);
                    model.User u = userMap.get(username);
                    if (u != null) c.addObserver(u);

                    departmentMap.get(dept).add(c);
                    complaints.add(c);
                    System.out.println("Complaint filed with ID: " + complaints.size());
                }
                case "3" -> {
                    System.out.println("Logging out.\n");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void bearerMenu(Scanner sc,
                                   String username,
                                   Map<String, Department> departmentMap,
                                   Map<String, String> bearerDeptMap) {
        System.out.println("Welcome, " + username + " (Office Bearer)");

        String dept = bearerDeptMap.get(username);
        if (dept == null) {
            System.out.println("⚠️  No department mapping for user '" + username + "'. Contact Admin.");
            return;
        }

        Department d = departmentMap.get(dept);
        while (true) {
            List<Complaint> complaints = d.getAllComplaints();
            System.out.println("\n== Department: " + dept + " ==");

            if (complaints.isEmpty()) {
                System.out.println("No complaints available.\n");
            } else {
                System.out.printf("%-5s %-40s %-30s %-10s %-15s %-15s\n",
                    "ID", "Title", "Category", "Priority", "State", "User");
                for (int i = 0; i < complaints.size(); i++) {
                    Complaint c = complaints.get(i);
                    System.out.printf("%-5d %-40s %-30s %-10d %-15s %-15s\n",
                        i + 1,
                        c.getDescription(),
                        c.getCategory(),
                        c.getPriority(),
                        c.getState().getStateName(),
                        c.getUser());
                }
            }

            System.out.println("\nEnter complaint ID to progress, or 0 to logout:");
            int id = Integer.parseInt(sc.nextLine());
            if (id == 0) break;

            if (id > 0 && id <= complaints.size()) {
                Complaint c = complaints.get(id - 1);
                c.getState().next(c);
                System.out.println("Updated:");
                c.showDetails();
            } else {
                System.out.println("Invalid ID");
            }
        }
        System.out.println("Logout. Bye.");
    }
}
