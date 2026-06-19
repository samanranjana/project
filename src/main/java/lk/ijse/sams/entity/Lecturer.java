package lk.ijse.sams.entity;

public class Lecturer {
    private String lecturerId;
    private String name;
    private String email;
    private String contactNo;

    public Lecturer() {}

    public Lecturer(String lecturerId, String name, String email, String contactNo) {
        this.lecturerId = lecturerId;
        this.name = name;
        this.email = email;
        this.contactNo = contactNo;
    }

    public String getLecturerId() { return lecturerId; }
    public void setLecturerId(String lecturerId) { this.lecturerId = lecturerId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
}