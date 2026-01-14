package service.impl;

import dto.Student.StudentDTO;
import dto.User.UserCreateDTO;
import entities.People.Student;
import mapper.StudentMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.ProfessorRepository;
import repository.StudentRepository;
import repository.UserRepository;
import service.UserService;

@Service
public class UserServiceImpl implements UserService {
    private StudentRepository studentRepository ;
    private ProfessorRepository professorRepository ;
    private UserRepository userRepository ;
    private StudentMapper studentMapper ;

    //used for jwt verification
    @Override
    public UserDetailsService userDetailsService() {
        return new UserDetailsService() {
            @Override
            public UserDetails loadUserByUsername(String usernameOrEmail) {
                return userRepository.findByUsernameOrEmail(usernameOrEmail)
                        .orElseThrow(() -> new UsernameNotFoundException("Username cannot be found")) ;
            }
        };
    }
}
