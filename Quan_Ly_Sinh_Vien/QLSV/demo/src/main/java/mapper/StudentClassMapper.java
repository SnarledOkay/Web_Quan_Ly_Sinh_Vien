package mapper;


import dto.StudentClass.StudentClassDTO;
import entities.University.StudentClass;

public class StudentClassMapper {
    public StudentClassDTO convertToDto(StudentClass studentClass){
        return new StudentClassDTO(studentClass.getClassId(),studentClass.getClassYearId(),
                studentClass.getMajorId(),studentClass.getProfessorId(),
                studentClass.getStudentList(),studentClass.getStatus());
    }
}
