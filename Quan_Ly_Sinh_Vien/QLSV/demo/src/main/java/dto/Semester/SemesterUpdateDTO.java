package dto.Semester;

public class SemesterUpdateDTO {
    private String startDate ;
    private String endDate ;
    private Integer semesterNumber ;

    public SemesterUpdateDTO(String startDate, String endDate, Integer semesterNumber) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.semesterNumber = semesterNumber;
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
}
