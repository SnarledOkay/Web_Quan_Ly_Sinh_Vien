package dto.Major;

public class MajorDTO {
    private String majorId ;
    private String classYearId ;
    private String majorName ;
    private Integer necessaryCredit ;

    public MajorDTO(String majorId, String classYearId, String majorName, Integer necessaryCredit) {
        this.majorId = majorId;
        this.classYearId = classYearId;
        this.majorName = majorName;
        this.necessaryCredit = necessaryCredit;
    }

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }

    public String getClassYearId() {
        return classYearId;
    }

    public void setClassYearId(String classYearId) {
        this.classYearId = classYearId;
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
