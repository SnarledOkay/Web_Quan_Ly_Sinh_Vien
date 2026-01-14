package dto.Subject;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public class SubjectUpdateDTO {
    private String subjectName ;

    @Min(value = 1, message = "Credit has to be positive")
    @Max(value = 40, message = "Necessary credit may not exceed 40")
    private Integer newCredit ;

    private String newDescription ;
    private String newSubjectGoal ;

    public SubjectUpdateDTO(String subjectName, Integer newCredit, String newDescription, String newSubjectGoal) {
        this.subjectName = subjectName;
        this.newCredit = newCredit;
        this.newDescription = newDescription;
        this.newSubjectGoal = newSubjectGoal;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public Integer getNewCredit() {
        return newCredit;
    }

    public void setNewCredit(Integer newCredit) {
        this.newCredit = newCredit;
    }

    public String getNewDescription() {
        return newDescription;
    }

    public void setNewDescription(String newDescription) {
        this.newDescription = newDescription;
    }

    public String getNewSubjectGoal() {
        return newSubjectGoal;
    }

    public void setNewSubjectGoal(String newSubjectGoal) {
        this.newSubjectGoal = newSubjectGoal;
    }
}
