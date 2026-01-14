package dto.Professor;

import dto.User.UserDTO;
import entities.Enums.Gender;
import entities.Enums.Location;
import entities.Enums.Role;
import entities.Enums.UniversityPosition;
import jakarta.persistence.*;

import java.util.List;
import java.util.Set;

public class ProfessorDTO extends UserDTO {
    private String professorId ;
    private List<UniversityPosition> positions ;
    private String majorId ;
    private String salary ;
    private String departmentId ;

    public ProfessorDTO(Integer userId, String username, String password, String email, String phoneNumber, String fullName, String dateOfBirth, Gender gender, Location locationOfBirth, Set<Role> roles, String professorId, List<UniversityPosition> positions, String majorId, String salary, String departmentId) {
        super(userId, username, password, email, phoneNumber, fullName, dateOfBirth, gender, locationOfBirth, roles);
        this.professorId = professorId;
        this.positions = positions;
        this.majorId = majorId;
        this.salary = salary;
        this.departmentId = departmentId;
    }

    public String getProfessorId() {
        return professorId;
    }

    public void setProfessorId(String professorId) {
        this.professorId = professorId;
    }

    public List<UniversityPosition> getPositions() {
        return positions;
    }

    public void setPositions(List<UniversityPosition> positions) {
        this.positions = positions;
    }

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }
}
