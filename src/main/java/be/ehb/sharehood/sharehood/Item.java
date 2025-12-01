package be.ehb.sharehood.sharehood;


import jakarta.persistence.*;

@Entity
@Table(name = "items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String availability;   // e.g. "AVAILABLE" / "UNAVAILABLE"
    private String location;

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setAvailability(String availability) { this.availability = availability; }
    public void setLocation(String location) { this.location = location; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public void setOwner(User owner) { this.owner = owner; }


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User owner;

    private String imageUrl;

    public Item() { }

    public Item(String title, String description, String availability,
                String location, String imageUrl, User owner) {
        this.title = title;
        this.description = description;
        this.availability = availability;
        this.location = location;
        this.imageUrl = imageUrl;
        this.owner = owner;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getAvailability() { return availability; }
    public String getLocation() { return location; }
    public String getImageUrl() { return imageUrl; }
    public User getOwner() { return owner; }
}

