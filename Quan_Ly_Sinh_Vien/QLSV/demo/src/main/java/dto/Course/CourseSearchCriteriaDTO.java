package dto.Course;

import entities.Enums.Weekday;

import java.time.LocalDate;
import java.time.LocalTime;

public class CourseSearchCriteriaDTO {
    private String keyword;
    private String majorId ;

    private String subjectId ;
    private String semesterId ;
    private String professorId;
    private Weekday weekday;

    private LocalTime fromTime ;
    private LocalDate fromDate ;
    private LocalDate endDate ;
    private Boolean hasAvailableSlots;

    public CourseSearchCriteriaDTO(String keyword, String majorId, String subjectId, String semesterId, String professorId, Weekday weekday, LocalTime fromTime, LocalDate fromDate, LocalDate endDate, Boolean hasAvailableSlots) {
        this.keyword = keyword;
        this.majorId = majorId;
        this.subjectId = subjectId;
        this.semesterId = semesterId;
        this.professorId = professorId;
        this.weekday = weekday;
        this.fromTime = fromTime;
        this.fromDate = fromDate;
        this.endDate = endDate;
        this.hasAvailableSlots = hasAvailableSlots;
    }

    public String getSemesterId() {
        return semesterId;
    }

    public void setSemesterId(String semesterId) {
        this.semesterId = semesterId;
    }

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(String subjectId) {
        this.subjectId = subjectId;
    }

    public String getProfessorId() {
        return professorId;
    }

    public void setProfessorId(String professorId) {
        this.professorId = professorId;
    }

    public Weekday getWeekday() {
        return weekday;
    }

    public void setWeekday(Weekday weekday) {
        this.weekday = weekday;
    }

    public LocalTime getFromTime() {
        return fromTime;
    }

    public void setFromTime(LocalTime fromTime) {
        this.fromTime = fromTime;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Boolean getHasAvailableSlots() {
        return hasAvailableSlots;
    }

    public void setHasAvailableSlots(Boolean hasAvailableSlots) {
        this.hasAvailableSlots = hasAvailableSlots;
    }
}
