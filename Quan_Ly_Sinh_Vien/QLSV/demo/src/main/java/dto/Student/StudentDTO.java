package dto.Student;

import dto.User.UserDTO;
import entities.Enums.Gender;
import entities.Enums.Location;
import entities.Enums.Role;
import entities.Enums.StudentStatus;

import java.util.Set;

public class StudentDTO extends UserDTO {
    private String studentId ;
    private String dateOfStart ;
    private StudentStatus status ;
    private Integer scholarship ;
    private String majorId;

    public StudentDTO(Integer userId, String username, String password, String email, String phoneNumber, String fullName, String dateOfBirth, Gender gender, Location locationOfBirth, Set<Role> roles, String studentId, String dateOfStart, StudentStatus status, Integer scholarship, String majorId) {
        super(userId, username, password, email, phoneNumber, fullName, dateOfBirth, gender, locationOfBirth, roles);
        this.studentId = studentId;
        this.dateOfStart = dateOfStart;
        this.status = status;
        this.scholarship = scholarship;
        this.majorId = majorId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDateOfStart() {
        return dateOfStart;
    }

    public void setDateOfStart(String dateOfStart) {
        this.dateOfStart = dateOfStart;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public Integer getScholarship() {
        return scholarship;
    }

    public void setScholarship(Integer scholarship) {
        this.scholarship = scholarship;
    }

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }
}
