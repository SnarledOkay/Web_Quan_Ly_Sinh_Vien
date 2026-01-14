package entities.People;

import entities.Enums.Role;
import entities.Enums.UniversityPosition;
import jakarta.persistence.*;

import java.util.List;

@Entity
@DiscriminatorValue("PROFESSOR")
public class Professor extends User {
    @Column(length = 20)
    private String professorId ;

    @Enumerated(EnumType.STRING)
    private List<UniversityPosition> positions ;

    private String majorId ;

    @Column(length = 20)
    private String salary ;

    @ManyToOne
    @JoinColumn(name = "Department_id")
    private String departmentId ;
    private boolean infoCompleted ;

    public Professor(){
        super();
        this.getRoles().add(Role.PROFESSOR);
    }

    public Professor(Integer userId, String username, String password, String professorId, List<UniversityPosition> positions, String majorId, String salary, String departmentId, boolean infoCompleted) {
        super(userId, username, password);
        this.professorId = professorId;
        this.positions = positions;
        this.majorId = majorId;
        this.salary = salary;
        this.departmentId = departmentId;
        this.infoCompleted = infoCompleted;
    }

    public String getProfessorId() {
        return professorId;
    }

    public void setProfessorId(String professorId) {
        this.professorId = professorId;
    }

    public List<UniversityPosition> getPositions() {
        return positions;
    }

    public void setPositions(List<UniversityPosition> positions) {
        this.positions = positions;
    }

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public boolean isInfoCompleted() {
        return infoCompleted;
    }

    public void setInfoCompleted(boolean infoCompleted) {
        this.infoCompleted = infoCompleted;
    }
}
