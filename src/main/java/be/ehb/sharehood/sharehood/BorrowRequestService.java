package be.ehb.sharehood.sharehood;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BorrowRequestService {

    private final BorrowRequestRepository repository;
    private final ItemService itemService;
    private final UserService userService;

    public BorrowRequestService(BorrowRequestRepository repository,
                                ItemService itemService,
                                UserService userService) {
        this.repository = repository;
        this.itemService = itemService;
        this.userService = userService;
    }

    public BorrowRequest createOrCancel(Long itemId, Long requesterId, String duration) {
        var existingOpt = repository.findByItemIdAndRequesterId(itemId, requesterId);
        if (existingOpt.isPresent()) {
            // cancel existing
            BorrowRequest existing = existingOpt.get();
            existing.setStatus("CANCELLED");
            return repository.save(existing);
        }

        Item item = itemService.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));
        User requester = userService.findById(requesterId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        BorrowRequest req = new BorrowRequest(requester, item, duration, "PENDING");
        return repository.save(req);
    }

    public BorrowRequest accept(Long requestId, Long ownerId) {
        BorrowRequest req = repository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Request not found"));

        // only owner of the item can accept
        if (req.getItem().getOwner().getId() != ownerId) {
            throw new IllegalArgumentException("Not allowed");
        }

        req.setStatus("ACCEPTED");
        return repository.save(req);
    }

    public BorrowRequest refuse(Long requestId, Long ownerId) {
        BorrowRequest req = repository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Request not found"));

        if (req.getItem().getOwner().getId() != ownerId) {
            throw new IllegalArgumentException("Not allowed");
        }

        req.setStatus("REFUSED");
        return repository.save(req);
    }

    public List<BorrowRequest> getRequestsForOwner(Long ownerId) {
        return repository.findByItemOwnerId(ownerId);
    }

    public List<BorrowRequest> getForUser(Long userId) {
        return repository.findByRequesterId(userId);
    }

    public void deleteByItem(Long itemId) {
        repository.deleteByItemId(itemId);
    }

}
