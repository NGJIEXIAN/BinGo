package com.bingo.backend.model;

import java.util.Locale;

public enum ScanCategory {
    BLUE("BLUE", true, 10, 0.05),
    BROWN("BROWN", true, 15, 0.12),
    ORANGE("ORANGE", true, 10, 0.08),
    GENERAL_WASTE("GENERAL_WASTE", false, 2, 0.0);

    private final String binColor;
    private final boolean isRecyclable;
    private final int points;
    private final double co2SavedKg;

    ScanCategory(String binColor, boolean isRecyclable, int points, double co2SavedKg){
        this.binColor = binColor;
        this.isRecyclable = isRecyclable;
        this.points = points;
        this.co2SavedKg = co2SavedKg;
    }

    public String getBinColor(){return binColor;}
    public boolean getIsRecyclable(){return isRecyclable;}
    public int getPoints(){return points;}
    public double getCo2SavedKg(){return co2SavedKg;}

    public static ScanCategory fromString(String value) {
        if (value==null || value.isBlank()) {
            return GENERAL_WASTE;
        }
        try {
            return ScanCategory.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return GENERAL_WASTE;
        }
    }
}
