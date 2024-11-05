package msl.rpamonitoring.application.Entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import msl.rpamonitoring.application.Enum.DaysOfWeek;
import msl.rpamonitoring.application.Enum.RepeatOption;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
 
import jakarta.persistence.*;
 

@Data                      
@NoArgsConstructor          
@AllArgsConstructor
@Entity         
public class BotSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;

    @ElementCollection
    private List<LocalTime> startTime;

    @ElementCollection
    private List<LocalTime> endTime;     

    @Enumerated(EnumType.STRING)
    private RepeatOption repeatOption;      

    @ElementCollection
    private List<DaysOfWeek> daysOfWeek;    
 
    @ElementCollection
    private List<Integer> monthlyDays; 
    
    @ElementCollection
    private List<LocalTime> notificationTime; 

    private boolean isActive;


    @ManyToOne
    @JoinColumn(name = "process_id")
    private Process process;  
 
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}