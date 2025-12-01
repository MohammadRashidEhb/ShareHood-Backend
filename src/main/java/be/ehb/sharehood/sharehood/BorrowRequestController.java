package be.ehb.sharehood.sharehood;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class BorrowRequestController {

    private final BorrowRequestService service;

    public BorrowRequestController(BorrowRequestService service) {
        this.service = service;
    }

    @PostMapping
    public BorrowRequest createOrCancel(@RequestParam Long itemId,
                                        @RequestParam Long userId,
                                        @RequestParam String duration) {
        return service.createOrCancel(itemId, userId, duration);
    }

    @PostMapping("/{id}/accept")
    public BorrowRequest accept(@PathVariable Long id, @RequestParam Long ownerId) {
        return service.accept(id, ownerId);
    }

    @PostMapping("/{id}/refuse")
    public BorrowRequest refuse(@PathVariable Long id, @RequestParam Long ownerId) {
        return service.refuse(id, ownerId);
    }

    // "Notifications" for owner: all requests for their items
    @GetMapping("/for-owner")
    public List<BorrowRequest> getForOwner(@RequestParam Long ownerId) {
        return service.getRequestsForOwner(ownerId);
    }

    @GetMapping("/for-user")
    public List<BorrowRequest> getForUser(@RequestParam Long userId) {
        return service.getForUser(userId);
    }
}
