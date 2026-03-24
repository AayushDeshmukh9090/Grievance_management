package observer;
import model.Complaint;


public interface Observer {
    void update(Complaint complaint);
}