package dto.Enrollment;

import entities.Enums.EnrollmentStatus;

import java.time.LocalDate;

public class EnrollmentDTO {
    private Integer enrollmentId ;
    private String studentId ;
    private String courseId ;
    private double finalScore ;
    private Integer scoreScale ;
    private LocalDate endDate ;

    private EnrollmentStatus status ;
    private String professorRemark ;

    public EnrollmentDTO(Integer enrollmentId, String studentId, String courseId, double finalScore, Integer scoreScale, LocalDate endDate, EnrollmentStatus status, String professorRemark) {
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

    public String getStudentId() {
        return studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public double getFinalScore() {
        return finalScore;
    }

    public Integer getScoreScale() {
        return scoreScale;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public String getProfessorRemark() {
        return professorRemark;
    }
}
