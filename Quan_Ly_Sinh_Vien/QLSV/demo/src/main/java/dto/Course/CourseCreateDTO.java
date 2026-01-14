package dto.Course;

import entities.Enums.Weekday;

import java.time.LocalDate;
import java.time.LocalTime;

public class CourseCreateDTO {
    private String courseId ;
    private String courseName ;

    private String majorId ;
    private String semesterId ;
    private String subjectId ;

    private Weekday weekday ;
    private LocalTime startTime ;
    private int durationMinute ;
    private LocalDate startDate ;
    private LocalDate endDate ;

    private int numberOfLesson ;
    private int credits ;
    private int admissionFee ;
    private int maxCapacity ;

    public CourseCreateDTO(){}

    public CourseCreateDTO(String courseId, String courseName, String majorId, String semesterId, String subjectId, Weekday weekday, LocalTime startTime, int durationMinute, LocalDate startDate, LocalDate endDate, int numberOfLesson, int credits, int admissionFee, int maxCapacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.majorId = majorId;
        this.semesterId = semesterId;
        this.subjectId = subjectId;
        this.weekday = weekday;
        this.startTime = startTime;
        this.durationMinute = durationMinute;
        this.startDate = startDate;
        this.endDate = endDate;
        this.numberOfLesson = numberOfLesson;
        this.credits = credits;
        this.admissionFee = admissionFee;
        this.maxCapacity = maxCapacity;
    }

    public String getSemesterId() {
        return semesterId;
    }

    public void setSemesterId(String semesterId) {
        this.semesterId = semesterId;
    }

    public String getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(String subjectId) {
        this.subjectId = subjectId;
    }

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }

    public int getDurationMinute() {
        return durationMinute;
    }

    public void setDurationMinute(int durationMinute) {
        this.durationMinute = durationMinute;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Weekday getWeekday() {
        return weekday;
    }

    public void setWeekday(Weekday weekday) {
        this.weekday = weekday;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getNumberOfLesson() {
        return numberOfLesson;
    }

    public void setNumberOfLesson(int numberOfLesson) {
        this.numberOfLesson = numberOfLesson;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getAdmissionFee() {
        return admissionFee;
    }

    public void setAdmissionFee(int admissionFee) {
        this.admissionFee = admissionFee;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
}
