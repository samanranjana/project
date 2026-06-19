package lk.ijse.sams.DTO;

public class AttendanceDTO {
    private String attendanceId;
    private String sessionId;
    private String regNumber;
    private String status;

    public AttendanceDTO() {}

    public AttendanceDTO(String attendanceId, String sessionId, String regNumber, String status) {
        this.attendanceId = attendanceId;
        this.sessionId = sessionId;
        this.regNumber = regNumber;
        this.status = status;
    }

    public String getAttendanceId() { return attendanceId; }
    public void setAttendanceId(String attendanceId) { this.attendanceId = attendanceId; }
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    public String getRegNumber() { return regNumber; }
    public void setRegNumber(String regNumber) { this.regNumber = regNumber; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}