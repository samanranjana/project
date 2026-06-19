package lk.ijse.sams.entity;

public class Session {
    private String sessionId;
    private String courseId;
    private String lecturerId;
    private String date;
    private String time;

    public Session() {}

    public Session(String sessionId, String courseId, String lecturerId, String date, String time) {
        this.sessionId = sessionId;
        this.courseId = courseId;
        this.lecturerId = lecturerId;
        this.date = date;
        this.time = time;
    }

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
    public String getLecturerId() { return lecturerId; }
    public void setLecturerId(String lecturerId) { this.lecturerId = lecturerId; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
}