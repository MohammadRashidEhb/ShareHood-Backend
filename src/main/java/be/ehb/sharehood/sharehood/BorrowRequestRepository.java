package be.ehb.sharehood.sharehood;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BorrowRequestRepository extends JpaRepository<BorrowRequest, Long> {

    Optional<BorrowRequest> findByItemIdAndRequesterId(Long itemId, Long requesterId);

    List<BorrowRequest> findByItemOwnerId(Long ownerId);
    List<BorrowRequest> findByRequesterId(Long requesterId);

    void deleteByItemId(Long itemId);


}
