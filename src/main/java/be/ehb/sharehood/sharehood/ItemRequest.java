package be.ehb.sharehood.sharehood;

public class ItemRequest {
    private String title;
    private String description;
    private String availability;
    private String location;
    private String imageUrl;
    private Long userId;

    public ItemRequest() { }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getAvailability() { return availability; }
    public String getLocation() { return location; }
    public String getImageUrl() { return imageUrl; }
    public Long getUserId() { return userId; }
}
