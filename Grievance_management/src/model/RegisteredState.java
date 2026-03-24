package model;

public class RegisteredState implements ComplaintState {
    public void next(Complaint complaint) {
        complaint.setState(new InProcessState());
    }
    public String getStateName() {
        return "Registered";
    }
}