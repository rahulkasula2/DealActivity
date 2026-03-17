package DealActivity.Service;



import DealActivity.dto.CreateDealActivityRequest;
import DealActivity.dto.DealActivityResponse;
import DealActivity.dto.UpdateDealActivityRequest;

import java.util.List;

public interface DealActivityService {

    DealActivityResponse createDealActivity(CreateDealActivityRequest request);

    List<DealActivityResponse> getActivitiesByDealId(Long dealId);

    DealActivityResponse updateDealActivity(Long activityId, UpdateDealActivityRequest request);

    void deleteDealActivity(Long activityId);
}
