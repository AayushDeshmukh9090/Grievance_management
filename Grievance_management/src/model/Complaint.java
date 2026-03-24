package model;

import observer.Observer;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Complaint extends Grievance {
    private List<Observer> observers = new ArrayList<>();
    private String category;
    private String department;
    private String user;
    private Date creationDate;
    private int priority;

    public Complaint(String description, String category, String department, String user, int priority) {
        super(description);
        this.category = category;
        this.department = department;
        this.user = user;
        this.creationDate = new Date();
        this.priority = priority;
    }

    @Override
    public void showDetails() {
        System.out.println("------------------------------------------------------------");
        System.out.printf("Title           : %s\n", description);
        System.out.printf("Category        : %s\n", category);
        System.out.printf("Department      : %s\n", department);
        System.out.printf("Priority        : %d\n", priority);
        System.out.printf("User            : %s\n", user);
        System.out.printf("Created On      : %s\n", creationDate.toString());
        System.out.printf("Current State   : %s\n", state.getStateName());
        System.out.println("------------------------------------------------------------\n");
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(this);
        }
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public String getDepartment() {
        return department;
    }

    public String getCategory() {
        return category;
    }

    public String getUser() {
        return user;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String getDescription() {
        return description;
    }
}
