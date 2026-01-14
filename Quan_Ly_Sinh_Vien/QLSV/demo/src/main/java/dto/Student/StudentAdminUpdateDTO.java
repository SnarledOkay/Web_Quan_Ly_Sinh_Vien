package dto.Student;

public class StudentAdminUpdateDTO {
    private String studentId ;
    private Integer scholarship ;
    private String majorId ;

    public StudentAdminUpdateDTO(){}

    public StudentAdminUpdateDTO(String studentId, Integer scholarship) {
        this.studentId = studentId;
        this.scholarship = scholarship;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public Integer getScholarship() {
        return scholarship;
    }

    public void setScholarship(Integer scholarship) {
        this.scholarship = scholarship;
    }
}
