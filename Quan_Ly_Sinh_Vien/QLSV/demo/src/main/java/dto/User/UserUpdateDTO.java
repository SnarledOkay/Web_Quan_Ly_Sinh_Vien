package dto.User;

import entities.Enums.Gender;
import entities.Enums.Location;
import entities.Enums.Role;

import java.util.HashSet;
import java.util.Set;

public class UserUpdateDTO {
    private String username ;
    private String email ;
    private String phoneNumber ;
    private String fullName ;
    private String dateOfBirth ;
    private Gender gender ;
    private Location locationOfBirth ;
    private Set<Role> roles = new HashSet<>() ;

    public UserUpdateDTO(String username, String email, String phoneNumber, String fullName, String dateOfBirth, Gender gender, Location locationOfBirth, Set<Role> roles) {
        this.username = username;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.locationOfBirth = locationOfBirth;
        this.roles = roles;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Location getLocationOfBirth() {
        return locationOfBirth;
    }

    public void setLocationOfBirth(Location locationOfBirth) {
        this.locationOfBirth = locationOfBirth;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}
