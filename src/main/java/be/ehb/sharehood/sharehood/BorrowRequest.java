package be.ehb.sharehood.sharehood;

import jakarta.persistence.*;

@Entity
@Table(name = "borrow_requests")
public class BorrowRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User requester;     // who wants to borrow

    @ManyToOne
    private Item item;          // which item

    private String duration;    // e.g. "3 days", "1 week"

    private String status;      // PENDING, CANCELLED

    public BorrowRequest() { }

    public BorrowRequest(User requester, Item item, String duration, String status) {
        this.requester = requester;
        this.item = item;
        this.duration = duration;
        this.status = status;
    }


    public Long getId() { return id; }
    public User getRequester() { return requester; }
    public Item getItem() { return item; }
    public String getDuration() { return duration; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}
