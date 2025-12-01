package be.ehb.sharehood.sharehood;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemService itemService;
    private final UserService userService;
    private final BorrowRequestService borrowRequestService;

    public ItemController(ItemService itemService,
                          UserService userService,
                          BorrowRequestService borrowRequestService) {
        this.itemService = itemService;
        this.userService = userService;
        this.borrowRequestService = borrowRequestService;
    }

    @PostMapping
    public Item create(@RequestBody ItemRequest request) {
        User owner = userService.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return itemService.addItemForUser(request, owner);
    }

    @GetMapping
    public List<Item> getAll() {
        return itemService.getAllItems();
    }

    @PutMapping("/{id}")
    public Item update(@PathVariable Long id,
                       @RequestBody ItemRequest request) {
        Item existing = itemService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));

        User owner = userService.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        // ownership check
        if (existing.getOwner().getId() != owner.getId()) {
            throw new IllegalArgumentException("Not allowed to edit this item");
        }

        // update fields on the existing entity (keep same id)
        existing.setTitle(request.getTitle());
        existing.setDescription(request.getDescription());
        existing.setAvailability(request.getAvailability());
        existing.setLocation(request.getLocation());
        existing.setImageUrl(request.getImageUrl());
        existing.setOwner(owner);

        return itemService.updateItem(existing);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, @RequestParam Long userId) {
        Item existing = itemService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));

        System.out.println("DEBUG DELETE: ownerId=" + existing.getOwner().getId()
                + " userId=" + userId);

        if (existing.getOwner().getId() != userId) {
            throw new IllegalArgumentException("Not allowed to delete this item");
        }

        borrowRequestService.deleteByItem(id);
        itemService.deleteItem(id);
    }
}

