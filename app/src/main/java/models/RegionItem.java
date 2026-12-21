package models;
public class RegionItem {
    private String name;
    private String country;
    private Continent continent;
    private VibeType vibe;
    private int orderIndex;

    public RegionItem() {
    }

    public RegionItem(String name, String country, Continent continent, VibeType vibe, int orderIndex) {
        this.name = name;
        this.country = country;
        this.continent = continent;
        this.vibe = vibe;
        this.orderIndex = orderIndex;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Continent getContinent() {
        return continent;
    }

    public void setContinent(Continent continent) {
        this.continent = continent;
    }

    public VibeType getVibe() {
        return vibe;
    }

    public void setVibe(VibeType vibe) {
        this.vibe = vibe;
    }

    public int getOrderIndex() {
        return orderIndex;
    }

    public void setOrderIndex(int orderIndex) {
        this.orderIndex = orderIndex;
    }
}