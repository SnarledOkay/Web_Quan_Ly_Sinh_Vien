package dto.Professor;

import entities.Enums.Gender;
import entities.Enums.Location;
import entities.Enums.UniversityPosition;

import java.util.List;

public class ProfessorSearchCriteriaDTO {
    private String keyword ;
    private Gender gender ;
    private Location locationOfBirth ;
    private String majorId ;
    private String departmentId ;
    private List<UniversityPosition> positions ;

    public ProfessorSearchCriteriaDTO(String keyword, Gender gender, Location locationOfBirth, String majorId, String departmentId, List<UniversityPosition> positions) {
        this.keyword = keyword;
        this.gender = gender;
        this.locationOfBirth = locationOfBirth;
        this.majorId = majorId;
        this.departmentId = departmentId;
        this.positions = positions;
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

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public List<UniversityPosition> getPositions() {
        return positions;
    }

    public void setPositions(List<UniversityPosition> positions) {
        this.positions = positions;
    }
}
