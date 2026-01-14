package entities.Enums;

public enum EnrollmentStatus {
    ONGOING("Student is still taking the course"),
    PASSED("Student has passed the course"),
    WITHDRAWN("Student has cancelled the course"),
    R_CANCELLED("Course has been cancelled"),
    FAILED("Student has failed the course"),
    TRANSFERRED("Student has been transferred to another course"),
    POSTPONED("Student has postponed continuing the course");

    private final String description ;

    EnrollmentStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
