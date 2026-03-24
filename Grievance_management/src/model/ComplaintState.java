package model;

public interface ComplaintState {
    void next(Complaint complaint);
    String getStateName();
}