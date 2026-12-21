package models;

import java.util.ArrayList;
import java.util.List;

public class PlaceItem {
    private String id;
    private String name;
    private String description;
    private Continent continent;
    private String country;
    private String regionId;
    private List<VibeType> vibes;
    private double latitude;
    private double longitude;
    private String imageUrl;

    public PlaceItem() {
        this.vibes = new ArrayList<>();
    }

    public PlaceItem(String id, String name, String description, Continent continent, String country,
                     String regionId, List<VibeType> vibes, double latitude, double longitude,
                     String imageUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.continent = continent;
        this.country = country;
        this.regionId = regionId;
        this.vibes = vibes != null ? vibes : new ArrayList<>();
        this.latitude = latitude;
        this.longitude = longitude;
        this.imageUrl = imageUrl;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Continent getContinent() {
        return continent;
    }

    public void setContinent(Continent continent) {
        this.continent = continent;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRegionId() {
        return regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public List<VibeType> getVibes() {
        return vibes;
    }

    public void setVibes(List<VibeType> vibes) {
        this.vibes = vibes != null ? vibes : new ArrayList<>();
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}