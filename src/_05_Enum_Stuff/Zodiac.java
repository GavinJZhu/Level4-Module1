package _05_Enum_Stuff;

public enum Zodiac {
    ARIES(0), TAURUS(1), GEMINI(2), CANCER(3), LEO(4), VIRGO(5),
    LIBRA(6), SCORPIO(7), SAGITTARIUS(8), CAPRICORN(9), AQUARIUS(10), PISCES(11);

    private final int val;

    Zodiac(int val) {
        this.val = val;
    }

    public int getVal() {
        return val;
    }
}
