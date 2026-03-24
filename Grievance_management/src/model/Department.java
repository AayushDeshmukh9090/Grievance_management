package model;

import java.util.ArrayList;
import java.util.List;

public class Department extends Grievance {
    private List<Grievance> children = new ArrayList<>();

    public Department(String description) {
        super(description);
    }

    public void add(Grievance grievance) {
        children.add(grievance);
    }

    @Override
    public void showDetails() {
        System.out.println("\n== Department/Node: " + description + " ==");
        for (Grievance g : children) {
            g.showDetails();
        }
    }

    @Override
    public void notifyObservers() {
        for (Grievance g : children) {
            g.notifyObservers();
        }
    }

    public List<Grievance> getChildren() {
        return children;
    }

    @Override
    public String getDescription() {
        return description;
    }

    public List<Complaint> getAllComplaints() {
        List<Complaint> result = new ArrayList<>();
        for (Grievance g : children) {
            if (g instanceof Complaint c) {
                result.add(c);
            } else if (g instanceof Department d) {
                result.addAll(d.getAllComplaints());
            }
        }
        return result;
    }
}
