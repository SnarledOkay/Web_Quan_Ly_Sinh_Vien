package dto.Major;

public class GraduationStatusDTO {
    private String studentId ;
    private String studentName ;
    private String majorId ;
    private Integer creditEarned ;
    private Integer creditRequired ;
    private boolean isEligibleForGraduation ;

    public GraduationStatusDTO() {}

    public GraduationStatusDTO(String studentId, String studentName, String majorId, Integer creditEarned, Integer creditRequired, boolean isEligibleForGraduation) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.majorId = majorId;
        this.creditEarned = creditEarned;
        this.creditRequired = creditRequired;
        this.isEligibleForGraduation = isEligibleForGraduation;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }

    public Integer getCreditEarned() {
        return creditEarned;
    }

    public void setCreditEarned(Integer creditEarned) {
        this.creditEarned = creditEarned;
    }

    public Integer getCreditRequired() {
        return creditRequired;
    }

    public void setCreditRequired(Integer creditRequired) {
        this.creditRequired = creditRequired;
    }

    public boolean isEligibleForGraduation() {
        return isEligibleForGraduation;
    }

    public void setEligibleForGraduation(boolean eligibleForGraduation) {
        isEligibleForGraduation = eligibleForGraduation;
    }
}
