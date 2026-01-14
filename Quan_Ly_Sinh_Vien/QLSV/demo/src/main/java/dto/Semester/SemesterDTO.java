package dto.Semester;

import entities.Enums.Status;

public class SemesterDTO {
    private String semesterId ;
    private String classYearId ;
    private String majorId ;
    private String startDate ;
    private String endDate ;
    private Integer semesterNumber ;
    private Status status ;

    public SemesterDTO(String semesterId, String classYearId, String majorId, String startDate, String endDate, Integer semesterNumber, Status status) {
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

    public String getClassYearId() {
        return classYearId;
    }

    public String getMajorId() {
        return majorId;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public Integer getSemesterNumber() {
        return semesterNumber;
    }

    public Status getStatus() {
        return status;
    }
}
