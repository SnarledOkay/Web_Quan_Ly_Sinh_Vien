package dto.Course;

import entities.Enums.Weekday;

import java.time.LocalDate;
import java.time.LocalTime;

public class CourseUpdateDTO {
    private String courseId ;
    private String courseName ;

    private String subjectId ;
    private String semesterId ;

    private Weekday weekday ;
    private LocalTime startTime ;
    private LocalDate startDate ;
    private LocalDate endDate ;

    private int numberOfLessons ;
    private int credits ;
    private int admissionFee ;
    private int maxCapacity ;

    public CourseUpdateDTO(){}

    public CourseUpdateDTO(String courseId, String courseName, String subjectId, String semesterId, Weekday weekday, LocalTime startTime, LocalDate startDate, LocalDate endDate, int numberOfLessons, int credits, int admissionFee, int maxCapacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.subjectId = subjectId;
        this.semesterId = semesterId;
        this.weekday = weekday;
        this.startTime = startTime;
        this.startDate = startDate;
        this.endDate = endDate;
        this.numberOfLessons = numberOfLessons;
        this.credits = credits;
        this.admissionFee = admissionFee;
        this.maxCapacity = maxCapacity;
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

    public String getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(String subjectId) {
        this.subjectId = subjectId;
    }

    public String getSemesterId() {
        return semesterId;
    }

    public void setSemesterId(String semesterId) {
        this.semesterId = semesterId;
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

    public int getNumberOfLessons() {
        return numberOfLessons;
    }

    public void setNumberOfLessons(int numberOfLessons) {
        this.numberOfLessons = numberOfLessons;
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
