package msl.rpamonitoring.application.Dto;

import lombok.Data;
import msl.rpamonitoring.application.Enum.Status;

@Data
public class BotUpdationExecutionDto {
    private Long processid;
    private Status status;
    private String remarks;
}
