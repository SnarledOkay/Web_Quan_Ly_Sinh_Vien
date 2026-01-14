package entities.Enums;

public enum StudentStatus {
    ONGOING("Student is still studying"),
    UNASSIGNED("Student is not assigned a class"),
    GRADUATED("Student has graduated"),
    SUSPENDED("Student is being suspended"),
    POSTPONED("Student has postponed his studies"),
    TERMINATED("Student has terminated his studies here");

    private final String description ;

    StudentStatus(String description) {
        this.description = description;
    }
}
