package dto.Subject;

import java.util.Set;

public class SubjectDTO {
    private String subjectId ;
    private String subjectName ;
    private Integer credit ;
    private String description ;
    private String subjectGoal ;
    private String departmentId ;

    private Set<String> prerequisiteSubjectsIds;

    public SubjectDTO(String subjectId, String subjectName, Integer credit, String description, String subjectGoal, String departmentId, Set<String> prerequisiteSubjectsIds) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.credit = credit;
        this.description = description;
        this.subjectGoal = subjectGoal;
        this.departmentId = departmentId;
        this.prerequisiteSubjectsIds = prerequisiteSubjectsIds;
    }

    public String getSubjectId() {
        return subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public Integer getCredit() {
        return credit;
    }

    public String getDescription() {
        return description;
    }

    public String getSubjectGoal() {
        return subjectGoal;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public Set<String> getPrerequisiteSubjectsIds() {
        return prerequisiteSubjectsIds;
    }
}
