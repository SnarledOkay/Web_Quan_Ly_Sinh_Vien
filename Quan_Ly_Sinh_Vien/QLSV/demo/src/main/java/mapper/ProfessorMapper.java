package mapper;

import dto.Professor.ProfessorDTO;
import entities.People.Professor;

public class ProfessorMapper {
    public ProfessorDTO convertToDTO(Professor professor){
        return new ProfessorDTO(professor.getUserId(),professor.getUsername(),professor.getPassword(),
                professor.getEmail(), professor.getPhoneNumber(), professor.getFullName(), professor.getDateOfBirth(),
                professor.getGender(),professor.getLocationOfBirth(),professor.getRoles(),
                professor.getProfessorId(), professor.getPositions(),professor.getMajorId(),
                professor.getSalary(), professor.getDepartmentId()) ;
    }

}
