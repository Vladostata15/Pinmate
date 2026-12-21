package models;

public enum VibeType {
    NATURE_TREK,
    WINTER_GLACIER,
    DESERT,
    BEACH_SURF,
    EXTREME,
    CITY_NIGHTLIFE,
    CHABAD;

    public static VibeType safeFromString(String value) {
        if (value == null) return null;
        try {
            return VibeType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}