package lk.ijse.sams.DTO;

class Studentdto{
    private String studentId;
    private String name;
    private String email;
    private String contact;

    public Studentdto(String studentId, String name, String email, String contact) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.contact = contact;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getContact() { return contact; }

    public void setStudentId(String studentId) { this.studentId = studentId; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setContact(String contact) { this.contact = contact; }
}