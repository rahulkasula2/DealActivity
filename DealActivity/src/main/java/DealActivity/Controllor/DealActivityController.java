package DealActivity.Controllor;


import DealActivity.Service.DealActivityService;
import DealActivity.dto.CreateDealActivityRequest;
import DealActivity.dto.DealActivityResponse;
import DealActivity.dto.UpdateDealActivityRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deal-activities")
public class DealActivityController {

    private final DealActivityService dealActivityService;

    public DealActivityController(DealActivityService dealActivityService) {
        this.dealActivityService = dealActivityService;
    }

    @PostMapping
    public ResponseEntity<DealActivityResponse> createDealActivity(
            @Valid @RequestBody CreateDealActivityRequest request) {
        DealActivityResponse response = dealActivityService.createDealActivity(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<DealActivityResponse>> getActivitiesByDeal(
            @RequestParam Long dealId) {
        List<DealActivityResponse> activities = dealActivityService
                .getActivitiesByDealId(dealId);
        return ResponseEntity.ok(activities);
    }

    @PutMapping("/{activityId}")
    public ResponseEntity<DealActivityResponse> updateDealActivity(
            @PathVariable Long activityId,
            @Valid @RequestBody UpdateDealActivityRequest request) {
        DealActivityResponse response = dealActivityService
                .updateDealActivity(activityId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{activityId}")
    public ResponseEntity<Void> deleteDealActivity(@PathVariable Long activityId) {
        dealActivityService.deleteDealActivity(activityId);
        return ResponseEntity.noContent().build();
    }
}
