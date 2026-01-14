package service;

import dto.User.PasswordChangeDTO;
import dto.User.UserLoginDTO;
import entities.People.User;

public interface AuthenticationService {
    UserLoginDTO login(String username,String password) ;
    void changePassword(Integer userId,PasswordChangeDTO dto);
    void resetPasswordWithToken(String token, String newPassword, String confirmPassword);
    void forgetPassword(String email);

    void logout(String token);
    boolean validateToken(String token);
    User getCurrentAuthenticatedUser() ;
    User getUserFromToken();

}
