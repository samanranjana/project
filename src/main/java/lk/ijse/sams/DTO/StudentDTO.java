package lk.ijse.sams.DTO;

public class StudentDTO {
    private String regNumber;
    private String name;
    private String email;
    private String contactNo;
    private String courseId;

    public StudentDTO() {}

    public StudentDTO(String regNumber, String name, String email, String contactNo, String courseId) {
        this.regNumber = regNumber;
        this.name = name;
        this.email = email;
        this.contactNo = contactNo;
        this.courseId = courseId;
    }

    public String getRegNumber() { return regNumber; }
    public void setRegNumber(String regNumber) { this.regNumber = regNumber; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
}
