package model;

public class CompletedState implements ComplaintState {
    public void next(Complaint complaint) {
        System.out.println("Complaint is already completed.");
    }
    public String getStateName() {
        return "Completed";
    }
}
