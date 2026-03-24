package model;

public class ComplaintFactory {
    public static Complaint createComplaint(String description, String category, String department, String user, int priority) {
        return new Complaint(description, category, department, user, priority);
    }
}