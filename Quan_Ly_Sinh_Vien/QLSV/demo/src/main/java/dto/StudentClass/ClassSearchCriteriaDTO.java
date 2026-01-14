package dto.StudentClass;

import entities.Enums.Status;

public class ClassSearchCriteriaDTO {
    private String classYearId ;
    private String majorId ;
    private String professorId ;
    private Status status ;

    public ClassSearchCriteriaDTO(String classYearId, String majorId, String professorId, Status status) {
        this.classYearId = classYearId;
        this.majorId = majorId;
        this.professorId = professorId;
        this.status = status;
    }

    public String getClassYearId() {
        return classYearId;
    }

    public void setClassYearId(String classYearId) {
        this.classYearId = classYearId;
    }

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }

    public String getProfessorId() {
        return professorId;
    }

    public void setProfessorId(String professorId) {
        this.professorId = professorId;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
