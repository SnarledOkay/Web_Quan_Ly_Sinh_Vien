package entities.University;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Major")
public class Major {
    @Id
    private String majorId ;

    private String classYearId ;
    private String majorName ;
    private Integer necessaryCredit ;

    public Major() {}

    public Major(String classYearId, String majorId, String majorName, Integer necessaryCredit) {
        this.classYearId = classYearId;
        this.majorId = majorId;
        this.majorName = majorName;
        this.necessaryCredit = necessaryCredit;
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

    public String getMajorName() {
        return majorName;
    }

    public void setMajorName(String majorName) {
        this.majorName = majorName;
    }

    public Integer getNecessaryCredit() {
        return necessaryCredit;
    }

    public void setNecessaryCredit(Integer necessaryCredit) {
        this.necessaryCredit = necessaryCredit;
    }
}
