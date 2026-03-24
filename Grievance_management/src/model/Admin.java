package model;

import java.util.*;

public class Admin {
    private static Admin instance;
    private final Department rootDepartment;

    // Private constructor so nobody else can instantiate
    private Admin(Department rootDepartment) {
        this.rootDepartment = rootDepartment;
    }

    /**
     * Returns the singleton Admin instance, creating it on first call.
     * @param rootDepartment the top‑level Department to monitor; 
     *        only used when the instance is first created.
     */
    public static synchronized Admin getInstance(Department rootDepartment) {
        if (instance == null) {
            instance = new Admin(rootDepartment);
        }
        return instance;
    }

    public void monitorComplaints() {
        int registered = 0, inProgress = 0, resolved = 0;
        Map<String, Integer> departmentWiseCount = new HashMap<>();

        Queue<Department> queue = new LinkedList<>();
        queue.add(rootDepartment);

        while (!queue.isEmpty()) {
            Department dept = queue.poll();
            int deptCount = 0;

            for (Grievance g : dept.getChildren()) {
                if (g instanceof Complaint complaint) {
                    deptCount++;
                    switch (complaint.getState().getStateName()) {
                        case "Registered" -> registered++;
                        case "In Process" -> inProgress++;
                        case "Completed"  -> resolved++;
                    }
                } else if (g instanceof Department subDept) {
                    queue.add(subDept);
                }
            }

            departmentWiseCount.put(dept.getDescription(), deptCount);
        }

        System.out.println("\n===== Admin Dashboard: Complaint Status Summary =====");
        System.out.println("Registered : " + registered);
        System.out.println("InProgress : " + inProgress);
        System.out.println("Resolved   : " + resolved);

        System.out.println("\n===== Complaints by Department =====");
        departmentWiseCount.forEach((dept, count) ->
            System.out.println("Department: " + dept + " | Complaints: " + count)
        );
    }
}
