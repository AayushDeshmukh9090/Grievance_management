package model;

public class InProcessState implements ComplaintState {
    public void next(Complaint complaint) {
        complaint.setState(new CompletedState());
    }
    public String getStateName() {
        return "In Process";
    }
}