package entities.Enums;

public enum LessonStatus {
    HELD("Lesson held"),
    CANCELLED("Lesson cancelled"),
    POSTPONED("Lesson postponed"),
    CATCHUP("Replace postponed class") ;

    private final String description ;

    LessonStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
