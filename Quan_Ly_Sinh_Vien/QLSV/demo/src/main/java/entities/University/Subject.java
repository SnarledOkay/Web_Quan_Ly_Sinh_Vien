package entities.University;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

public class Subject {
    @Id
    private String subjectId ;
    private String subjectName ;
    private Integer credit ;
    private String description ;
    private String subjectGoal ;
    private String departmentId ;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "prerequisite_subject", joinColumns = @JoinColumn(name = "subject_id"))
    @Column(name = "required_subject_id")
    private Set<String> prerequisiteSubjectIds = new HashSet<>();

    public Subject() {}

    public Subject(String subjectId, String subjectName, Integer credit, String description, String subjectGoal, String departmentId, Set<String> prerequisiteSubjectIds) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.credit = credit;
        this.description = description;
        this.subjectGoal = subjectGoal;
        this.departmentId = departmentId;
        this.prerequisiteSubjectIds = prerequisiteSubjectIds;
    }

    public Set<String> getPrerequisiteSubjectIds() {
        return prerequisiteSubjectIds;
    }

    public void setPrerequisiteSubjectIds(Set<String> prerequisiteSubjectIds) {
        this.prerequisiteSubjectIds = prerequisiteSubjectIds;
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

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }
}
