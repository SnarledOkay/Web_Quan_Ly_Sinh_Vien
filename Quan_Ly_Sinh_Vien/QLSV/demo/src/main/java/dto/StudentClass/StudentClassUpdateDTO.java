package dto.StudentClass;

public class StudentClassUpdateDTO {
    private String studentClassId ;
    private String majorId ;
    private String classYearId ;
    private String professorId ;

    public StudentClassUpdateDTO(String studentClassId, String majorId, String classYearId, String professorId) {
        this.studentClassId = studentClassId;
        this.majorId = majorId;
        this.classYearId = classYearId;
        this.professorId = professorId;
    }

    public String getStudentClassId() {
        return studentClassId;
    }

    public void setStudentClassId(String studentClassId) {
        this.studentClassId = studentClassId;
    }

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }

    public String getClassYearId() {
        return classYearId;
    }

    public void setClassYearId(String classYearId) {
        this.classYearId = classYearId;
    }

    public String getProfessorId() {
        return professorId;
    }

    public void setProfessorId(String professorId) {
        this.professorId = professorId;
    }
}
