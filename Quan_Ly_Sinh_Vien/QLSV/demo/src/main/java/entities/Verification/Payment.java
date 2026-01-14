package entities.Verification;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.List;

public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer paymentId ;

    private String studentId ;
    private List<String> courseId ;
    private Integer originalMoney ;
    private Integer studentScholarship ;

    @Column(nullable = false)
    private Integer totalMoney ;

    @Column(nullable = false)
    private String dateOfPayment ;

    public Payment(Integer paymentId, String studentId, List<String> courseId, Integer originalMoney, Integer studentScholarship, Integer totalMoney, String dateOfPayment) {
        this.paymentId = paymentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.originalMoney = originalMoney;
        this.studentScholarship = studentScholarship;
        this.totalMoney = totalMoney;
        this.dateOfPayment = dateOfPayment;
    }

    public String getDateOfPayment() {
        return dateOfPayment;
    }

    public void setDateOfPayment(String dateOfPayment) {
        this.dateOfPayment = dateOfPayment;
    }

    public Integer getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Integer paymentId) {
        this.paymentId = paymentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public List<String> getCourseId() {
        return courseId;
    }

    public void setCourseId(List<String> courseId) {
        this.courseId = courseId;
    }

    public Integer getOriginalMoney() {
        return originalMoney;
    }

    public void setOriginalMoney(Integer originalMoney) {
        this.originalMoney = originalMoney;
    }

    public Integer getStudentScholarship() {
        return studentScholarship;
    }

    public void setStudentScholarship(Integer studentScholarship) {
        this.studentScholarship = studentScholarship;
    }

    public Integer getTotalMoney() {
        return totalMoney;
    }

    public void setTotalMoney(Integer totalMoney) {
        this.totalMoney = totalMoney;
    }
}
