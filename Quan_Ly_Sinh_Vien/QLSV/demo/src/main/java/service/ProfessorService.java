package service;

import dto.Professor.ProfessorDTO;
import dto.Professor.ProfessorSearchCriteriaDTO;
import dto.User.UserCreateDTO;
import dto.User.UserUpdateDTO;

import java.util.List;

public interface ProfessorService {
    ProfessorDTO createProfessor(UserCreateDTO dto);
    List<ProfessorDTO> bulkCreateProfessor(List<UserCreateDTO> dto);
    ProfessorDTO updateProfessor(String professorId, UserUpdateDTO dto);

    ProfessorDTO getProfessorById(String professorId);
    List<ProfessorDTO> bulkGetProfessorById(List<String> professorIds);
    List<ProfessorDTO> findProfessorsByCriteria(ProfessorSearchCriteriaDTO dto) ;

    void deleteProfessor(String professorId);
    void bulkDeleteProfessor(List<String> professorIds);

    long getTotalProfessorCount();
}
