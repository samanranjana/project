package lk.ijse.sams.dto;

public class SessionDTO {
    private String sessionId;
    private String courseId;
    private String lecturerId;
    private String date;
    private String time;

    public SessionDTO(String sessionId, String courseId, String lecturerId, String date, String time) {
        this.sessionId = sessionId;
        this.courseId = courseId;
        this.lecturerId = lecturerId;
        this.date = date;
        this.time = time;
    }

    public String getSessionId() { return sessionId; }
    public String getCourseId() { return courseId; }
    public String getLecturerId() { return lecturerId; }
    public String getDate() { return date; }
    public String getTime() { return time; }
}