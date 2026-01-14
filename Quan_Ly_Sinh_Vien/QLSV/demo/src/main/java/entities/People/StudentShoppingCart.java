package entities.People;

import java.util.List;

public class StudentShoppingCart {
    private String studentId ;
    private List<String> coursesID ;

    public StudentShoppingCart(String studentId, List<String> coursesID) {
        this.studentId = studentId;
        this.coursesID = coursesID;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public List<String> getCoursesID() {
        return coursesID;
    }

    public void setCoursesID(List<String> coursesID) {
        this.coursesID = coursesID;
    }
}
