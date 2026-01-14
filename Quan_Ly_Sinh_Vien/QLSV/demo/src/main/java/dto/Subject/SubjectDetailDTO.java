package dto.Subject;

import entities.People.Student;
import entities.University.Subject;

import java.util.List;

public class SubjectDetailDTO {
    private String subjectId ;
    private String subjectName ;
    private Integer credit ;
    private String description ;
    private String subjectGoal ;
    private String departmentId ;
    private List<Subject> studentList;

    public SubjectDetailDTO(String subjectId, String subjectName, Integer credit, String description, String subjectGoal, String departmentId, List<Subject> studentList) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.credit = credit;
        this.description = description;
        this.subjectGoal = subjectGoal;
        this.departmentId = departmentId;
        this.studentList = studentList;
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

    public List<Subject> getStudentList() {
        return studentList;
    }

    public void setStudentList(List<Subject> studentList) {
        this.studentList = studentList;
    }
}
