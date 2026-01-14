package dto.User;

import entities.Enums.Gender;
import entities.Enums.Location;
import entities.Enums.Role;

import java.util.HashSet;
import java.util.Set;

public class UserDTO {
    private Integer userId ;
    private String username ;
    private String password ;
    private String email ;
    private String phoneNumber ;
    private String fullName ;
    private String dateOfBirth ;
    private Gender gender ;
    private Location locationOfBirth ;
    private Set<Role> roles = new HashSet<>() ;

    public UserDTO(Integer userId, String username, String password, String email, String phoneNumber, String fullName, String dateOfBirth, Gender gender, Location locationOfBirth, Set<Role> roles) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.locationOfBirth = locationOfBirth;
        this.roles = roles;
    }

    public Gender getGender() {
        return gender;
    }

    public Integer getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public Location getLocationOfBirth() {
        return locationOfBirth;
    }

    public Set<Role> getRoles() {
        return roles;
    }
}
