package entities.Verification;

import entities.Enums.ScoreScale;
import entities.Enums.EnrollmentStatus;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer enrollmentId ;
    private String studentId ;
    private String courseId ;

    private Double finalScore ;
    private ScoreScale scoreScale ;
    private LocalDate endDate ;

    private EnrollmentStatus status ;
    private String professorRemark ;

    public Enrollment(String studentId, String courseId, EnrollmentStatus status) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.status = status;
    }

    public Enrollment(Integer enrollmentId, String studentId, String courseId, Double finalScore, ScoreScale scoreScale, LocalDate endDate, EnrollmentStatus status, String professorRemark) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.finalScore = finalScore;
        this.scoreScale = scoreScale;
        this.endDate = endDate;
        this.status = status;
        this.professorRemark = professorRemark;
    }

    public Integer getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(Integer enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public Double getFinalScore() {
        return finalScore;
    }

    public void setFinalScore(Double finalScore) {
        this.finalScore = finalScore;
    }

    public ScoreScale getScoreScale() {
        return scoreScale;
    }

    public void setScoreScale(ScoreScale scoreScale) {
        this.scoreScale = scoreScale;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }

    public String getProfessorRemark() {
        return professorRemark;
    }

    public void setProfessorRemark(String professorRemark) {
        this.professorRemark = professorRemark;
    }
}
