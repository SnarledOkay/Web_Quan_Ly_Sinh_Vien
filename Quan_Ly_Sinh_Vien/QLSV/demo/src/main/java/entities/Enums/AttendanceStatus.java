package entities.Enums;

public enum AttendanceStatus {
    PARTICIPATED("participated"),
    ABSENT_WITH_REASON("Absent with reason"),
    ABSENT_NO_REASON("Absent without reason");

    private final String description ;

    AttendanceStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
