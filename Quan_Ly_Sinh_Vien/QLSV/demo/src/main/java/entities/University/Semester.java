package entities.University;

import entities.Enums.Status;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Semester")
public class Semester {
    @Id
    private String semesterId ;
    private String classYearId ;
    private String majorId ;
    private String startDate ;
    private String endDate ;
    private Integer semesterNumber ;
    private Status status ;

    public Semester(String semesterId, String classYearId, String majorId, String startDate, String endDate, Integer semesterNumber, Status status) {
        this.semesterId = semesterId;
        this.classYearId = classYearId;
        this.majorId = majorId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.semesterNumber = semesterNumber;
        this.status = status;
    }

    public String getSemesterId() {
        return semesterId;
    }

    public void setSemesterId(String semesterId) {
        this.semesterId = semesterId;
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

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public Integer getSemesterNumber() {
        return semesterNumber;
    }

    public void setSemesterNumber(Integer semesterNumber) {
        this.semesterNumber = semesterNumber;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
