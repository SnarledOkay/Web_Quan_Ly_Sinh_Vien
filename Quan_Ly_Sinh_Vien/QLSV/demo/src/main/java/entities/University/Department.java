package entities.University;

import jakarta.persistence.Id;

import java.time.LocalDate;

public class Department {
    @Id
    private String departmentId ;
    private String departmentName ;

    private String headProfessorId ;
    private String viceProfessorId ;
    private Integer numberOfProfessor ;

    private String contactTelephone ;
    private String contactEmail ;
    private LocalDate dateOfCreation;
    private String description ;

    public Department(String departmentId, String departmentName, String headProfessorId, String viceProfessorId, Integer numberOfProfessor, String contactTelephone, String contactEmail, LocalDate dateOfCreation, String description) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.headProfessorId = headProfessorId;
        this.viceProfessorId = viceProfessorId;
        this.numberOfProfessor = numberOfProfessor;
        this.contactTelephone = contactTelephone;
        this.contactEmail = contactEmail;
        this.dateOfCreation = dateOfCreation;
        this.description = description;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getHeadProfessorId() {
        return headProfessorId;
    }

    public void setHeadProfessorId(String headProfessorId) {
        this.headProfessorId = headProfessorId;
    }

    public String getViceProfessorId() {
        return viceProfessorId;
    }

    public void setViceProfessorId(String viceProfessorId) {
        this.viceProfessorId = viceProfessorId;
    }

    public Integer getNumberOfProfessor() {
        return numberOfProfessor;
    }

    public void setNumberOfProfessor(Integer numberOfProfessor) {
        this.numberOfProfessor = numberOfProfessor;
    }

    public String getContactTelephone() {
        return contactTelephone;
    }

    public void setContactTelephone(String contactTelephone) {
        this.contactTelephone = contactTelephone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public LocalDate getDateOfCreation() {
        return dateOfCreation;
    }

    public void setDateOfCreation(LocalDate dateOfCreation) {
        this.dateOfCreation = dateOfCreation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
