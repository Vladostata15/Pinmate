package models;



public enum Continent {
    SOUTH_AMERICA,
    ASIA,
    AUSTRALIA;

    public static Continent fromString(String value) {
        try {
            return valueOf(value.trim().toUpperCase());
        } catch (Exception e) {
            return null;
        }
    }
}
