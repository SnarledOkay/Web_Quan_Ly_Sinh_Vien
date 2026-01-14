package service;

import dto.Student.StudentAdminUpdateDTO;
import dto.Student.StudentCreateDTO;
import dto.Student.StudentDTO;
import dto.Student.StudentSearchCriteriaDTO;
import dto.User.UserCreateDTO;
import dto.User.UserUpdateDTO;
import entities.Enums.StudentStatus;
import entities.People.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

public interface StudentService {
    StudentDTO createStudent(StudentCreateDTO dto);
    List<StudentDTO> bulkCreateStudents(List<StudentCreateDTO> dtos);
    StudentDTO updateStudent(String studentId, UserUpdateDTO updateInfo);

    //Delete students
    void deleteStudent(String studentId);
    void deleteStudentsByIds(List<String> studentIds);

    // Retrieval operations (keeping these as they may include additional logic)
    StudentDTO getStudentById(String studentId);
    List<StudentDTO> getAllStudents();
    List<StudentDTO> getStudentsByIds(List<String> studentIds);
    List<StudentDTO> findStudentsByCriteria(StudentSearchCriteriaDTO dto);

    // Statistical operations
    long getTotalStudentCount();
    long getActiveStudentCount();
    long getInactiveStudentCount();

    // Bulk operations with validation
    void updateStudentStatus(String studentId, StudentStatus status);
    void updateStudentScholarship(String studentId, int scholarship);
    StudentDTO changeStudentMajor(String studentId, String majorId);
    void bulkChangeMajor(Set<String> studentIds, String majorId);
    void bulkUpdateStatus(Set<String> studentIds, StudentStatus status);
    void bulkUpdateScholarship(Set<String> studentIds, int scholarship);

}
