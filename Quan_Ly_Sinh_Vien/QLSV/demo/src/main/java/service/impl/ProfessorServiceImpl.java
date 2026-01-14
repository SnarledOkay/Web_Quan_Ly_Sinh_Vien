package service.impl;

import dto.Professor.ProfessorDTO;
import dto.User.UserCreateDTO;
import entities.People.Professor;
import mapper.ProfessorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.ProfessorRepository;
import repository.UserRepository;
import service.ProfessorService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProfessorServiceImpl implements ProfessorService {
    private UserRepository userRepository ;
    private ProfessorRepository professorRepository ;

    @Autowired
    private ProfessorMapper professorMapper ;

    @Override
    public ProfessorDTO createProfessor(UserCreateDTO dto) {
        Professor newProfessor = new Professor();
        if(userRepository.existsByUsername(dto.getUsername())){
            throw new IllegalStateException("Username is already used by another user");
        }
        newProfessor.setUsername(dto.getUsername());
        newProfessor.setPassword(dto.getPassword());

        newProfessor.setFullName(dto.getFullName());
        newProfessor.setGender(dto.getGender());
        newProfessor.setDateOfBirth(dto.getDateOfBirth());
        newProfessor.setRoles(dto.getRoles());

        newProfessor.setCreatedAt(LocalDateTime.now());
        newProfessor.setUpdatedAt(LocalDateTime.now());
        newProfessor.setInfoCompleted(false);

        Professor savedProfessor = professorRepository.save(newProfessor);
        return professorMapper.convertToDTO(savedProfessor) ;
    }

    @Override
    public List<ProfessorDTO> bulkCreateProfessor(List<UserCreateDTO> dto) {
        return List.of();
    }
}
