package dto.StudentClass;

import entities.Enums.Status;
import java.util.HashSet;
import java.util.Set;

public class StudentClassDTO {
    private String classId ;
    private String classYearId ;
    private String majorId ;
    private String professorId ;
    private Set<String> studentList = new HashSet<>();
    private Status status ;

    public StudentClassDTO(String classId, String classYearId, String majorId, String professorId, Set<String> studentList, Status status) {
        this.classId = classId;
        this.classYearId = classYearId;
        this.majorId = majorId;
        this.professorId = professorId;
        this.studentList = studentList;
        this.status = status;
    }

    public String getClassId() {
        return classId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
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

    public Set<String> getStudentList() {
        return studentList;
    }

    public void setStudentList(Set<String> studentList) {
        this.studentList = studentList;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
