package dto.Enrollment;

import entities.Enums.ScoreScale;
import entities.Enums.EnrollmentStatus;

public class EnrollmentSearchCriteriaDTO {
    private String studentId ;
    private String courseId ;
    private Double lowerLimitScore ;
    private Double upperLimitScore;
    private ScoreScale scoreScale ;
    private EnrollmentStatus status ;

    public EnrollmentSearchCriteriaDTO() {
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

    public Double getLowerLimitScore() {
        return lowerLimitScore;
    }

    public void setLowerLimitScore(Double lowerLimitScore) {
        this.lowerLimitScore = lowerLimitScore;
    }

    public Double getUpperLimitScore() {
        return upperLimitScore;
    }

    public void setUpperLimitScore(Double upperLimitScore) {
        this.upperLimitScore = upperLimitScore;
    }

    public ScoreScale getScoreScale() {
        return scoreScale;
    }

    public void setScoreScale(ScoreScale scoreScale) {
        this.scoreScale = scoreScale;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }
}
