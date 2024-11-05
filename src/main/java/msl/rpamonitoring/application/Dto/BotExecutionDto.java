package msl.rpamonitoring.application.Dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;
import msl.rpamonitoring.application.Enum.Status;

@Data
public class BotExecutionDto {
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalTime notificationTime;
    private LocalDate date;
    private Status status;
    private String remarks;
    private boolean isAccepted;
    private String acceptedBy;  
    private LocalTime createdAt;
    private LocalTime updatedAt;
    private Long processId;
    private Long userId;

}
