package DealActivity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateDealActivityRequest {

    @NotNull(message = "Deal ID is required")
    private Long dealId;

    @NotBlank(message = "Activity type is required")
    private String activityType;

    private String notes;

    private LocalDate nextFollowUpDate;
}

