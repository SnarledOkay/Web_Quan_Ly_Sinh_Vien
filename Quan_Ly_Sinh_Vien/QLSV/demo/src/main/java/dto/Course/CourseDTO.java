package dto.Course;

import entities.Enums.Status;
import entities.Enums.Weekday;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

public class CourseDTO {
    private String courseId ;
    private String courseName ;

    private String majorName ;
    private String subjectName ;
    private String semesterId ;

    private String professorId ;

    private Weekday weekday ;
    private LocalTime startTime ;
    private LocalTime endTime ;
    private Integer durationMinute ;
    private LocalDate startDate ;
    private LocalDate endDate ;

    private int numberOfLessons ;
    private int credits ;
    private int admissionFee ;

    private Set<String> studentList ;
    private int maxCapacity ;
    private Status status ;

    public CourseDTO() {}

    public CourseDTO(String courseId, String courseName, String majorName, String subjectName, String semesterId, String professorId, Weekday weekday, LocalTime startTime, LocalTime endTime, Integer durationMinute, LocalDate startDate, LocalDate endDate, int numberOfLessons, int credits, int admissionFee, Set<String> studentList, int maxCapacity, Status status) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.majorName = majorName;
        this.subjectName = subjectName;
        this.semesterId = semesterId;
        this.professorId = professorId;
        this.weekday = weekday;
        this.startTime = startTime;
        this.endTime = endTime;
        this.durationMinute = durationMinute;
        this.startDate = startDate;
        this.endDate = endDate;
        this.numberOfLessons = numberOfLessons;
        this.credits = credits;
        this.admissionFee = admissionFee;
        this.studentList = studentList;
        this.maxCapacity = maxCapacity;
        this.status = status;
    }

    public String getMajorName() {
        return majorName;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getSemesterId() {
        return semesterId;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getProfessorId() {
        return professorId;
    }

    public Weekday getWeekday() {
        return weekday;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public int getDurationMinute() {
        return durationMinute;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public int getNumberOfLessons() {
        return numberOfLessons;
    }

    public int getCredits() {
        return credits;
    }

    public int getAdmissionFee() {
        return admissionFee;
    }

    public Set<String> getStudentList() {
        return studentList;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public Status getStatus() {
        return status;
    }
}
