package dto.Student;

import entities.Enums.Gender;
import entities.Enums.Location;

public class StudentSearchCriteriaDTO {
    private String keyword ;
    private Gender gender ;
    private Location locationOfBirth ;
    private String majorId ;

    public StudentSearchCriteriaDTO(String keyword, Gender gender, Location locationOfBirth, String majorId) {
        this.keyword = keyword;
        this.gender = gender;
        this.locationOfBirth = locationOfBirth;
        this.majorId = majorId;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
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

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }
}
