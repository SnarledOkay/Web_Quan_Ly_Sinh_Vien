package dto.Student;

import dto.User.UserCreateDTO;
import entities.Enums.Gender;
import entities.Enums.Role;

import java.util.Set;

public class StudentCreateDTO extends UserCreateDTO {
    private String classYear ;

    public StudentCreateDTO(String username, String password, String fullName, String dateOfBirth, Gender gender, Set<Role> roles, String majorId, String classYear) {
        super(username, password, fullName, dateOfBirth, gender, roles, majorId);
        this.classYear = classYear;
    }

    public String getClassYear() {
        return classYear;
    }

    public void setClassYear(String classYear) {
        this.classYear = classYear;
    }
}
