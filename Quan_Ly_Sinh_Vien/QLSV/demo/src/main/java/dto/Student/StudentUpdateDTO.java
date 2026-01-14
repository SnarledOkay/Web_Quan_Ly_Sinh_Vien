package dto.Student;

import entities.Enums.Location;

public class StudentUpdateDTO {
    private String fullName ;
    private String dateOfBirth ;
    private int gender ;
    private Location locationOfBirth;
    private String email;
    private String phoneNumber;

    public StudentUpdateDTO() {
    }

    public StudentUpdateDTO(String fullName, String dateOfBirth, int gender, Location locationOfBirth, String email, String phoneNumber) {
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.locationOfBirth = locationOfBirth;
        this.email = email;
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

    public int getGender() {
        return gender;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public Location getLocationOfBirth() {
        return locationOfBirth;
    }

    public void setLocationOfBirth(Location locationOfBirth) {
        this.locationOfBirth = locationOfBirth;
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
}
