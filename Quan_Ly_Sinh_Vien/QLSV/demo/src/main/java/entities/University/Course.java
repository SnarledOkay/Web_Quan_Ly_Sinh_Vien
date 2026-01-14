package entities.University;

import entities.Enums.Status;
import entities.Enums.Weekday;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Courses")
public class Course {
    @Id
    private String courseId ;
    private String courseName ;
    private String professorId ;

    private String majorId ;
    private String subjectId ;
    private String semesterId ;

    private Weekday weekday ;
    private LocalTime startTime ;
    private Integer durationMinute ;
    private LocalTime endTime ;
    private LocalDate startDate ;
    private LocalDate endDate ;

    private Integer lessonNumber ;
    private Integer credit;
    private Integer admissionFee ;

    private Integer capacity ;

    @ElementCollection
    @CollectionTable(name = "Course_students", joinColumns = @JoinColumn(name = "course_id"))
    @Column(name = "Student_id")
    private Set<String> studentList = new HashSet<>();
    private Status status ;

    @PrePersist
    @PreUpdate
    public void calculateEndTime(){
        if(startTime != null && durationMinute != null){
            this.endTime = startTime.plusMinutes(durationMinute);
        }
    }

    public Course() {}

    public Course(String courseId, String courseName, String professorId, String majorId, String subjectId, String semesterId, Weekday weekday, LocalTime startTime, Integer durationMinute, LocalTime endTime, LocalDate startDate, LocalDate endDate, Integer lessonNumber, Integer credit, Integer admissionFee, Integer capacity, Set<String> studentList, Status status) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.professorId = professorId;
        this.majorId = majorId;
        this.subjectId = subjectId;
        this.semesterId = semesterId;
        this.weekday = weekday;
        this.startTime = startTime;
        this.durationMinute = durationMinute;
        this.endTime = endTime;
        this.startDate = startDate;
        this.endDate = endDate;
        this.lessonNumber = lessonNumber;
        this.credit = credit;
        this.admissionFee = admissionFee;
        this.capacity = capacity;
        this.studentList = studentList;
        this.status = status;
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

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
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

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public Integer getDurationMinute() {
        return durationMinute;
    }

    public void setDurationMinute(Integer durationMinute) {
        this.durationMinute = durationMinute;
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

    public Integer getLessonNumber() {
        return lessonNumber;
    }

    public void setLessonNumber(Integer lessonNumber) {
        this.lessonNumber = lessonNumber;
    }

    public Integer getCredit() {
        return credit;
    }

    public void setCredit(Integer credit) {
        this.credit = credit;
    }

    public Integer getAdmissionFee() {
        return admissionFee;
    }

    public void setAdmissionFee(Integer admissionFee) {
        this.admissionFee = admissionFee;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Set<String> getStudentList() {
        return studentList;
    }

    public void setStudentList(Set<String> studentList) {
        this.studentList = studentList;
    }
}
