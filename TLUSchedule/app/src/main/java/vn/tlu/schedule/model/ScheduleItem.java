package vn.tlu.schedule.model;


public class ScheduleItem {
    public enum Status { UPCOMING, CANCELLED, DONE }


    private String subjectName;
    private String classCode;
    private String timeRange; // "7:30 - 9:10"
    private String room; // "P.201"
    private String teacher; // "TS. Nguyễn Văn A"
    private String content; // "Lập trình hướng đối tượng - Kế thừa"
    private Status status; // UPCOMING / CANCELLED / DONE
    private String reason; // lý do nghỉ nếu CANCELLED
    private String noteBadge; // Sắp tới / Nghỉ dạy / Đã học


    public ScheduleItem(String subjectName, String classCode, String timeRange, String room, String teacher,
                        String content, Status status, String reason, String noteBadge) {
        this.subjectName = subjectName;
        this.classCode = classCode;
        this.timeRange = timeRange;
        this.room = room;
        this.teacher = teacher;
        this.content = content;
        this.status = status;
        this.reason = reason;
        this.noteBadge = noteBadge;
    }


    public String getSubjectName() { return subjectName; }
    public String getClassCode() { return classCode; }
    public String getTimeRange() { return timeRange; }
    public String getRoom() { return room; }
    public String getTeacher() { return teacher; }
    public String getContent() { return content; }
    public Status getStatus() { return status; }
    public String getReason() { return reason; }
    public String getNoteBadge() { return noteBadge; }
}