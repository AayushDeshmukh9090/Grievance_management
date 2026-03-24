package model;

public abstract class Grievance {
    protected String description;
    protected ComplaintState state;

    public Grievance(String description) {
        this.description = description;
        this.state = new RegisteredState();
    }

    public abstract void showDetails();
    public void setState(ComplaintState state) {
        this.state = state;
        notifyObservers();
    }
    public ComplaintState getState() {
        return state;
    }
    public abstract void notifyObservers();
    public abstract String getDescription();
}
