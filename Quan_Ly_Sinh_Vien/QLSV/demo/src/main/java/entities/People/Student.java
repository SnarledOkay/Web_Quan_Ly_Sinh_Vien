package entities.People;

import entities.Enums.Role;
import entities.Enums.StudentStatus;
import jakarta.persistence.*;

@Entity
@DiscriminatorValue("Student")
public class Student extends User {
    @Column(length = 20)
    private String studentId ;

    private String classYear ;

    @Column(length = 20)
    private String dateOfStart ;

    @Enumerated(EnumType.STRING)
    private StudentStatus status ;

    private Integer scholarship ;

    @ManyToOne
    @JoinColumn(name = "major_id")
    private String majorId ;

    public Student(){
        super();
        this.getRoles().add(Role.STUDENT) ;
    }

    public Student(Integer userId, String username, String password) {
        super(userId, username, password);
        this.getRoles().add(Role.STUDENT);
    }

    public Student(Integer userId, String username, String password, String studentId, String classYear, String dateOfStart, StudentStatus status, Integer scholarship, String majorId) {
        super(userId, username, password);
        this.studentId = studentId;
        this.classYear = classYear;
        this.dateOfStart = dateOfStart;
        this.status = status;
        this.scholarship = scholarship;
        this.majorId = majorId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getDateOfStart() {
        return dateOfStart;
    }

    public void setDateOfStart(String dateOfStart) {
        this.dateOfStart = dateOfStart;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public Integer getScholarship() {
        return scholarship;
    }

    public void setScholarship(Integer scholarship) {
        this.scholarship = scholarship;
    }

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }

    public String getClassYear() {
        return classYear;
    }

    public void setClassYear(String classYear) {
        this.classYear = classYear;
    }
}
