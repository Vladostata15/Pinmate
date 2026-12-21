package models;

import java.util.ArrayList;
import java.util.List;

public class TripPlan {
    private String id;
    private String tripTitle;
    private String summaryLabel;
    private List<RegionItem> regions;
    private List<String> selectedPlaceIds;

    public TripPlan() {
        this.regions = new ArrayList<>();
        this.selectedPlaceIds = new ArrayList<>();
    }

    public TripPlan(String id, String tripTitle, String summaryLabel) {
        this();
        this.id = id;
        this.tripTitle = tripTitle;
        this.summaryLabel = summaryLabel;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTripTitle() { return tripTitle; }
    public void setTripTitle(String tripTitle) { this.tripTitle = tripTitle; }

    public String getSummaryLabel() { return summaryLabel; }
    public void setSummaryLabel(String summaryLabel) { this.summaryLabel = summaryLabel; }

    public List<RegionItem> getRegions() { return regions; }
    public void setRegions(List<RegionItem> regions) {
        this.regions = regions != null ? regions : new ArrayList<>();
    }

    public List<String> getSelectedPlaceIds() { return selectedPlaceIds; }
    public void setSelectedPlaceIds(List<String> selectedPlaceIds) {
        this.selectedPlaceIds = selectedPlaceIds != null ? selectedPlaceIds : new ArrayList<>();
    }


}