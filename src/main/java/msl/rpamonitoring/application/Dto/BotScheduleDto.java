package msl.rpamonitoring.application.Dto;

import java.time.LocalTime;
import java.util.List;

import lombok.Data;
import msl.rpamonitoring.application.Enum.DaysOfWeek;
import msl.rpamonitoring.application.Enum.RepeatOption;

@Data
public class BotScheduleDto {
    private Long userId;            
    private Long processId;         
    private List<LocalTime> startTime; 
    private RepeatOption repeatOption; 
    private List<DaysOfWeek> daysOfWeek; 
    private List<Integer> monthlyDays;  
    private boolean isActive; 
}
