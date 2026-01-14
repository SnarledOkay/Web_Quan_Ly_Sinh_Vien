package mapper;

import dto.Student.StudentDTO;
import entities.People.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    public StudentDTO convertToDTO(Student student){
        return new StudentDTO(student.getUserId(), student.getUsername(), student.getPassword(), student.getEmail(),
                student.getPhoneNumber(),student.getFullName(), student.getDateOfBirth(),student.getGender(),
                student.getLocationOfBirth(),student.getRoles(),student.getStudentId(),student.getDateOfStart(),
                student.getStatus(),student.getScholarship(),student.getMajorId());
    }
}
