package service;

// Student ID: 232-35-088

import java.util.ArrayList;
import model.Complaint;

public class ComplaintService {

    private ArrayList<Complaint> complaints = new ArrayList<>();

    public boolean addComplaint(Complaint complaint) {

        if (searchComplaint(complaint.getComplaintId()) != null) {
            return false;
        }

        complaints.add(complaint);
        return true;
    }

    public ArrayList<Complaint> getAllComplaints() {
        return complaints;
    }

    public Complaint searchComplaint(String id) {

        for (Complaint c : complaints) {

            if (c.getComplaintId().equalsIgnoreCase(id)) {
                return c;
            }
        }

        return null;
    }

    public boolean updateComplaint(String id, String name,
            String email, String department,
            String category, String description) {

        Complaint c = searchComplaint(id);

        if (c != null) {

            c.setName(name);
            c.setEmail(email);
            c.setDepartment(department);
            c.setCategory(category);
            c.setDescription(description);

            return true;
        }

        return false;
    }

    public boolean deleteComplaint(String id) {

        Complaint c = searchComplaint(id);

        if (c != null) {

            complaints.remove(c);
            return true;
        }

        return false;
    }
}