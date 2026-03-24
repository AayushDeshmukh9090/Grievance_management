package model;

import observer.Observer;
import model.Complaint;

public class User implements Observer {
    private final String name;
    private final String username;

    public User(String name, String username) {
        this.name = name;
        this.username = username;
    }

    @Override
    public void update(Complaint complaint) {
        System.out.println("[Notification] " + name
            + ", your complaint '" + complaint.getDescription() + "' in " + complaint.getCategory()
            + " is now " + complaint.getState().getStateName());
    }

    public String getName() { return name; }
    public String getUsername() { return username; }
}