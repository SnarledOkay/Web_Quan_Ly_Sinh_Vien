package entities.Enums;

public enum Status {
    UPCOMING,
    ACTIVE,
    COMPLETED,
    CANCELLED,
    SUSPENDED,
    ENDED ;

    @Override
    public String toString() {
        String name = name().toLowerCase();
        return name.substring(0,1).toUpperCase() + name.substring(1) ;
    }
}
