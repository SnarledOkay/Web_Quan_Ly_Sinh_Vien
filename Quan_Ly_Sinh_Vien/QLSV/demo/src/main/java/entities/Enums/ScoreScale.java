package entities.Enums;

public enum ScoreScale {
    SCALE_4(4),
    SCALE_10(10),
    SCALE_100(100),
    SCALE_0(0);

    private final int value ;

    ScoreScale(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
