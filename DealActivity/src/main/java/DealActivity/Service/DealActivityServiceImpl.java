package DealActivity.Service;


import DealActivity.Repository.DealActivityRepository;
import DealActivity.dto.CreateDealActivityRequest;
import DealActivity.dto.DealActivityResponse;
import DealActivity.dto.UpdateDealActivityRequest;
import DealActivity.entity.DealActivity;
import DealActivity.entity.DealActivityStatus;
import DealActivity.entity.DealActivityType;
import DealActivity.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DealActivityServiceImpl implements DealActivityService {

    private final DealActivityRepository dealActivityRepository;

    public DealActivityServiceImpl(DealActivityRepository dealActivityRepository) {
        this.dealActivityRepository = dealActivityRepository;
    }

    @Override
    public DealActivityResponse createDealActivity(CreateDealActivityRequest request) {
        DealActivityType activityType = DealActivityType.valueOf(
                request.getActivityType().toUpperCase());

        DealActivity activity = DealActivity.builder()
                .dealId(request.getDealId())
                .activityType(activityType)
                .notes(request.getNotes())
                .nextFollowUpDate(request.getNextFollowUpDate())
                .status(DealActivityStatus.OPEN)
                .build();

        DealActivity saved = dealActivityRepository.save(activity);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DealActivityResponse> getActivitiesByDealId(Long dealId) {
        List<DealActivity> activities = dealActivityRepository
                .findByDealIdOrderByCreatedAtDesc(dealId);
        return activities.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DealActivityResponse updateDealActivity(Long activityId,
                                                   UpdateDealActivityRequest request) {
        DealActivity activity = dealActivityRepository.findById(activityId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Deal activity not found with id: " + activityId));

        if (request.getNotes() != null) {
            activity.setNotes(request.getNotes());
        }
        if (request.getNextFollowUpDate() != null) {
            activity.setNextFollowUpDate(request.getNextFollowUpDate());
        }
        if (request.getStatus() != null && !request.getStatus().isBlank()) {
            activity.setStatus(DealActivityStatus.valueOf(
                    request.getStatus().toUpperCase()));
        }

        DealActivity updated = dealActivityRepository.save(activity);
        return toResponse(updated);
    }

    @Override
    public void deleteDealActivity(Long activityId) {
        DealActivity activity = dealActivityRepository.findById(activityId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Deal activity not found with id: " + activityId));
        dealActivityRepository.delete(activity);
    }

    private DealActivityResponse toResponse(DealActivity activity) {
        return DealActivityResponse.builder()
                .activityId(activity.getActivityId())
                .dealId(activity.getDealId())
                .activityType(activity.getActivityType().name())
                .notes(activity.getNotes())
                .nextFollowUpDate(activity.getNextFollowUpDate())
                .createdBy(activity.getCreatedBy())
                .createdAt(activity.getCreatedAt())
                .status(activity.getStatus().name())
                .build();
    }
}

