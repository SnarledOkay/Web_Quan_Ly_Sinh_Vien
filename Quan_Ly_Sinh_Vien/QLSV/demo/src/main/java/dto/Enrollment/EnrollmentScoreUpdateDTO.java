package dto.Enrollment;

import java.time.LocalDate;

public class EnrollmentScoreUpdateDTO {
    private double finalScore ;
    private Integer scoreScale ;
    private LocalDate endDate ;
    private String professorRemark ;

    public EnrollmentScoreUpdateDTO(double finalScore, Integer scoreScale, LocalDate endDate, String professorRemark) {
        this.finalScore = finalScore;
        this.scoreScale = scoreScale;
        this.endDate = endDate;
        this.professorRemark = professorRemark;
    }

    public double getFinalScore() {
        return finalScore;
    }

    public void setFinalScore(double finalScore) {
        this.finalScore = finalScore;
    }

    public Integer getScoreScale() {
        return scoreScale;
    }

    public void setScoreScale(Integer scoreScale) {
        this.scoreScale = scoreScale;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getProfessorRemark() {
        return professorRemark;
    }

    public void setProfessorRemark(String professorRemark) {
        this.professorRemark = professorRemark;
    }
}
