package be.ehb.sharehood.sharehood;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public Item addItem(Item item) {
        return repository.save(item);
    }

    public List<Item> getAllItems() {
        return repository.findAll();
    }

    public Item addItemForUser(ItemRequest req, User owner) {
        Item item = new Item(
                req.getTitle(),
                req.getDescription(),
                req.getAvailability(),
                req.getLocation(),
                req.getImageUrl(),
                owner
        );
        return repository.save(item);
    }

    public Optional<Item> findById(Long id) {
        return repository.findById(id);
    }

    public Item updateItem(Item item) {
        return repository.save(item);
    }

    public void deleteItem(Long id) {
        repository.deleteById(id);
    }


}
