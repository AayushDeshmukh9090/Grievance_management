import model.*;
import java.util.*;

public class DataLoader {
    public static List<Complaint> loadSampleComplaints(Map<String, Department> deptMap) {
        Complaint[] arr = new Complaint[]{
            ComplaintFactory.createComplaint("AC not working in BH-1","Air Conditioner Repair","Electrical","ansh",1),
            ComplaintFactory.createComplaint("Leaking tap in CP-1 lab","Plumbing Issues","Plumbing","ayush",2),
            ComplaintFactory.createComplaint("Broken tiles in LH-5","Civil and Infra Related","Civil","miten",2),
            ComplaintFactory.createComplaint("RO filter not working in Mess","RO Water Purifier Repair","Housekeeping","romit",1),
            ComplaintFactory.createComplaint("No internet in BH-3","IT","IT","arpit",1),
            ComplaintFactory.createComplaint("Lights flickering in Library","Electricity Related","Electrical","ram",3),
            ComplaintFactory.createComplaint("Blocked drain near Cafeteria","Water Leakages","Plumbing","shyam",2),
            ComplaintFactory.createComplaint("Dust in AC duct in LH-12","Air Ducts Related Repairs","Electrical","parth",3)
        };
        List<Complaint> list = new ArrayList<>();
        for (Complaint c : arr) {
            deptMap.get(c.getDepartment()).add(c);
            list.add(c);
        }
        return list;
    }
}
