package service.impl;

import dto.User.PasswordChangeDTO;
import dto.User.UserLoginDTO;
import entities.People.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.UserRepository;
import service.AuthenticationService;

import java.util.Optional;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    @Autowired
    private UserRepository userRepository ;

    @Override
    public UserLoginDTO login(String username, String password) {
        Optional<User> user = userRepository.findByUsernameOrEmail(username) ;
        if(user.isEmpty()){
            throw new RuntimeException("Username or email cannot be found") ;
        }
        User loginUser = user.get() ;
        if(!password.equals(loginUser.getPassword())){
            throw new RuntimeException("Password does not match") ;
        }
        return new UserLoginDTO(username,password);
    }

    @Override
    public void changePassword(Integer userId, PasswordChangeDTO dto) {
        if(dto.getNewPassword().equals(dto.getOldPassword())){
            throw new IllegalStateException("New password must be different from old one");
        }
        if(!dto.getConfirmPassword().equals(dto.getNewPassword())){
            throw new IllegalStateException("Password does not match") ;
        }

        Optional<User> user = userRepository.findById(userId);
        if(user.isEmpty()){
            throw new RuntimeException("User cannot be found");
        }
        User changedUser = user.get();
        changedUser.setPassword(dto.getConfirmPassword());
        userRepository.save(changedUser);
    }

    @Override
    public void resetPassword(Integer userId) {
        Optional<User> user = userRepository.findById(userId);
        if(user.isEmpty()){
            throw new RuntimeException("User cannot be found");
        }
        User changedUser = user.get() ;
        changedUser.setPassword("88888888");
        User savedUser = userRepository.save(changedUser);
    }
}
