package dev.lpa;

public enum Generation {

    GEN_Z(2001,2025) {
        {
            System.out.println("this is gen z ");
        }
    },
    MILLENNIAL(1981, 2002),
    GEN_X(123,123),
    BABY_BOOMER(23423,1231),
    SILENT_GENERATION(234,455),
    GREATEST_GENERATION(234,777);

    private final int startYear;
    private final int endYear;

    Generation() {
        this(2002,2004);
    }

    Generation(int startYear, int endYear) {
        this.startYear = startYear;
        this.endYear = endYear;
        System.out.println(this + " " + startYear + " - " + endYear);
    }
}
