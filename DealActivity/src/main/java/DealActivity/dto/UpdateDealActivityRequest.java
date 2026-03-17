package DealActivity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateDealActivityRequest {

    private String notes;

    private LocalDate nextFollowUpDate;

    private String status;
}

