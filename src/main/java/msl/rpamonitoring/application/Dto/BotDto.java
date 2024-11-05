package msl.rpamonitoring.application.Dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;

@Data
public class BotDto {           
    private Long processId;         
    private String processName;      
    private LocalTime startTime; 
    private LocalTime endTime; 
    private LocalTime notificationTime;
    private LocalDate date;
}