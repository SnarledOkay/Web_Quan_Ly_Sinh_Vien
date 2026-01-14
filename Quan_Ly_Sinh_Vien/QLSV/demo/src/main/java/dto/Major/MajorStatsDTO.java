package dto.Major;

public class MajorStatsDTO {
    private String majorId ;
    private String majorName ;
    private Integer totalStudents ;
    private Integer totalNumberOfClass ;
    private double averageStudentGPA ;

    public MajorStatsDTO() {}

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

    public Integer getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(Integer totalStudents) {
        this.totalStudents = totalStudents;
    }

    public Integer getTotalNumberOfClass() {
        return totalNumberOfClass;
    }

    public void setTotalNumberOfClass(Integer totalNumberOfClass) {
        this.totalNumberOfClass = totalNumberOfClass;
    }

    public double getAverageStudentGPA() {
        return averageStudentGPA;
    }

    public void setAverageStudentGPA(double averageStudentGPA) {
        this.averageStudentGPA = averageStudentGPA;
    }
}
