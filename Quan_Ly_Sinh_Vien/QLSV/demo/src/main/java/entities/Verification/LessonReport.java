package entities.Verification;

import entities.Enums.LessonStatus;
import jakarta.persistence.Id;

import java.util.List;

public class LessonReport {
    @Id
    private String reportId ;
    private String courseId ;
    private String date ;
    private String timeOfDay ;
    private List<String> participants ;
    private String professorId ;
    private LessonStatus lessonStatus ;
    private String professorRemark ;

    public LessonReport(String reportId, String courseId, String date, String timeOfDay, List<String> participants, String professorId, LessonStatus lessonStatus) {
        this.reportId = reportId;
        this.courseId = courseId;
        this.date = date;
        this.timeOfDay = timeOfDay;
        this.participants = participants;
        this.professorId = professorId;
        this.lessonStatus = lessonStatus;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTimeOfDay() {
        return timeOfDay;
    }

    public void setTimeOfDay(String timeOfDay) {
        this.timeOfDay = timeOfDay;
    }

    public List<String> getParticipants() {
        return participants;
    }

    public void setParticipants(List<String> participants) {
        this.participants = participants;
    }

    public String getProfessorId() {
        return professorId;
    }

    public void setProfessorId(String professorId) {
        this.professorId = professorId;
    }

    public LessonStatus getLessonStatus() {
        return lessonStatus;
    }

    public void setLessonStatus(LessonStatus lessonStatus) {
        this.lessonStatus = lessonStatus;
    }

    public String getProfessorRemark() {
        return professorRemark;
    }

    public void setProfessorRemark(String professorRemark) {
        this.professorRemark = professorRemark;
    }
}
