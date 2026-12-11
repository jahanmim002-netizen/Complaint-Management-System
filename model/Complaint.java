package model;

// Student ID: 232-35-088

public class Complaint extends Person {

    private String complaintId;
    private String department;
    private String category;
    private String description;

    public Complaint(String complaintId, String name,
            String email, String department,
            String category, String description) {

        super(name, email);

        this.complaintId = complaintId;
        this.department = department;
        this.category = category;
        this.description = description;
    }

    public String getComplaintId() {
        return complaintId;
    }

    public String getDepartment() {
        return department;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public void displayDetails() {

        System.out.println("Complaint ID: " + complaintId);
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Department: " + department);
        System.out.println("Category: " + category);
        System.out.println("Description: " + description);
    }
}