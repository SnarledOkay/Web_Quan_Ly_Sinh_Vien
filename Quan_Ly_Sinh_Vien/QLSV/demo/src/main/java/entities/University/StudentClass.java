package entities.University;

import entities.Enums.Status;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Classes")
public class StudentClass {
    @Id
    private String classId ;
    private String classYearId ;
    private String majorId ;

    @ElementCollection
    @CollectionTable(name = "Class_students", joinColumns = @JoinColumn(name = "class_id"))
    @Column(name = "Student_id")
    private Set<String> studentList = new HashSet<>();

    private String professorId ;
    private Status status ;

    public StudentClass(){}

    public StudentClass(String classId, String classYearId, String majorId, Set<String> studentList, String professorId, Status status) {
        this.classId = classId;
        this.classYearId = classYearId;
        this.majorId = majorId;
        this.studentList = studentList;
        this.professorId = professorId;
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

    public Set<String> getStudentList() {
        return studentList;
    }

    public void setStudentList(Set<String> studentList) {
        this.studentList = studentList;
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
