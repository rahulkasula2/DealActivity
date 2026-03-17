package DealActivity.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DealActivityResponse {

    private Long activityId;
    private Long dealId;
    private String activityType;
    private String notes;
    private LocalDate nextFollowUpDate;
    private String createdBy;
    private LocalDateTime createdAt;
    private String status;
}

