package dto.Subject;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public class SubjectCreateDTO {
    @NotBlank(message = "Subject's ID is required")
    private String subjectId ;

    @NotBlank(message = "Subject's name is required")
    private String subjectName ;

    @NotNull(message = "Department is required to manage")
    private String departmentId ;

    @Min(value = 1, message = "Credit must be positive")
    @Max(value = 40, message = "Credit must be no more than 40")
    private Integer credit ;

    private String description ;
    private String subjectGoal ;

    private Set<String> prerequisiteSubjectsIds ;

    public SubjectCreateDTO(String subjectId, String subjectName, String departmentId, Integer credit, String description, String subjectGoal, Set<String> prerequisiteSubjectsIds) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.departmentId = departmentId;
        this.credit = credit;
        this.description = description;
        this.subjectGoal = subjectGoal;
        this.prerequisiteSubjectsIds = prerequisiteSubjectsIds;
    }

    public String getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(String subjectId) {
        this.subjectId = subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public Integer getCredit() {
        return credit;
    }

    public void setCredit(Integer credit) {
        this.credit = credit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSubjectGoal() {
        return subjectGoal;
    }

    public void setSubjectGoal(String subjectGoal) {
        this.subjectGoal = subjectGoal;
    }

    public Set<String> getPrerequisiteSubjectsIds() {
        return prerequisiteSubjectsIds;
    }

    public void setPrerequisiteSubjectsIds(Set<String> prerequisiteSubjectsIds) {
        this.prerequisiteSubjectsIds = prerequisiteSubjectsIds;
    }
}
