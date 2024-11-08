package msl.rpamonitoring.application.Entity;

import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import msl.rpamonitoring.application.Enum.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class BotExecution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalTime startTime;
    private LocalTime endTime;
    private LocalTime notiicationTime;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String remarks;

    private boolean isAccepted;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User acceptedBy;

    @ManyToOne
    @JoinColumn(name="process_id")
    private Process process;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}   
