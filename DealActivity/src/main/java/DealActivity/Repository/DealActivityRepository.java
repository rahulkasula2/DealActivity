package DealActivity.Repository;


import DealActivity.entity.DealActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DealActivityRepository extends JpaRepository<DealActivity, Long> {

    List<DealActivity> findByDealIdOrderByCreatedAtDesc(Long dealId);
}

