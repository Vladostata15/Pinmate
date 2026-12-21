package models;

import android.graphics.Color;

public class VibeStyle {

    public static int getColor(VibeType vibe) {
        if (vibe == null) return Color.GRAY;
        switch (vibe) {
            case NATURE_TREK:
                return Color.parseColor("#2E7D32");
            case WINTER_GLACIER:
                return Color.parseColor("#0288D1");
            case DESERT:
                return Color.parseColor("#EF6C00");
            case BEACH_SURF:
                return Color.parseColor("#00897B");
            case EXTREME:
                return Color.parseColor("#D84315");
            case CITY_NIGHTLIFE:
                return Color.parseColor("#3949AB");
            case CHABAD:
                return Color.parseColor("#6A1B9A");
            default:
                return Color.GRAY;
        }
    }

    public static String getLabel(VibeType vibe) {
        if (vibe == null) return "";
        switch (vibe) {
            case NATURE_TREK:
                return "טרקים וטבע";
            case WINTER_GLACIER:
                return "שלג וקרחונים";
            case DESERT:
                return "מדבר";
            case BEACH_SURF:
                return "חופים וגלישה";
            case EXTREME:
                return "אקסטרים";
            case CITY_NIGHTLIFE:
                return "עיר וחיי לילה";
            case CHABAD:
                return "בית חב\"ד";
            default:
                return "";
        }
    }
}