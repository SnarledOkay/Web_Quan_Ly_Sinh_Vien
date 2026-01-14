package entities.Verification;

import entities.Enums.AttendanceStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "Attendance"
        ,uniqueConstraints = @UniqueConstraint(columnNames = {"studentId","lesson_report_id"}))
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer attendanceId ;
    private String studentId ;

    @ManyToOne
    @JoinColumn(name = "lesson_report_id", nullable = false)
    private LessonReport lessonReport ;

    @Enumerated(EnumType.STRING)
    private AttendanceStatus attendanceStatus ;
    private String professorRemark ;

    public Attendance(Integer attendanceId, String studentId, LessonReport lessonReport, AttendanceStatus attendanceStatus, String professorRemark) {
        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.lessonReport = lessonReport;
        this.attendanceStatus = attendanceStatus;
        this.professorRemark = professorRemark;
    }

    public Integer getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(Integer attendanceId) {
        this.attendanceId = attendanceId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public LessonReport getLessonReport() {
        return lessonReport;
    }

    public void setLessonReport(LessonReport lessonReport) {
        this.lessonReport = lessonReport;
    }

    public AttendanceStatus getAttendanceStatus() {
        return attendanceStatus;
    }

    public void setAttendanceStatus(AttendanceStatus attendanceStatus) {
        this.attendanceStatus = attendanceStatus;
    }

    public String getProfessorRemark() {
        return professorRemark;
    }

    public void setProfessorRemark(String professorRemark) {
        this.professorRemark = professorRemark;
    }
}
