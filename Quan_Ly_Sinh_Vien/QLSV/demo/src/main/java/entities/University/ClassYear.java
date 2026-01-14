package entities.University;

import entities.Enums.Status;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Class_Year")
public class ClassYear {
    @Id
    private String classYearId ;

    private String startDate ;
    private String endDate ;
    private Status status ;

    public ClassYear(String classYearId, String startDate, String endDate, Status status) {
        this.classYearId = classYearId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public String getClassYearId() {
        return classYearId;
    }

    public void setClassYearId(String classYearId) {
        this.classYearId = classYearId;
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

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
