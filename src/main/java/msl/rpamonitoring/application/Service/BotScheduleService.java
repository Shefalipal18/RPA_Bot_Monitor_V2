package msl.rpamonitoring.application.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import msl.rpamonitoring.application.Dto.BotScheduleDto;
import msl.rpamonitoring.application.Entity.BotSchedule;
import msl.rpamonitoring.application.Repository.BotScheduleRepository;
import msl.rpamonitoring.application.Repository.ProcessRepository;
import msl.rpamonitoring.application.Repository.UserRepository;

import msl.rpamonitoring.application.Entity.Process;
import msl.rpamonitoring.application.Entity.User;


@Service
public class BotScheduleService {
    @Autowired
    private BotScheduleRepository botScheduleRepository;

    @Autowired
    private ProcessRepository processRepository;

    @Autowired
    private UserRepository  userRepository;

    public BotSchedule createBotSchedule(BotScheduleDto botScheduleDto) {
        Process process = processRepository.findById(botScheduleDto.getProcessId())
        .orElseThrow(() -> new RuntimeException("Process not found"));

        User user = userRepository.findById(botScheduleDto.getUserId())
        .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<BotSchedule> existingBotSchedule = botScheduleRepository.findByProcess(process);
        if (existingBotSchedule.isPresent()) {
            throw new RuntimeException("A BotSchedule already exists for this process");
        }

        BotSchedule botSchedule = new BotSchedule();

        botSchedule.setCreatedAt(LocalDateTime.now());

        List<LocalTime> startTimes = botScheduleDto.getStartTime().stream()
                                     .sorted()
                                     .collect(Collectors.toList());
        
        List<LocalTime> endTimes = startTimes.stream()
                                      .map(startTime -> startTime.plusMinutes(process.getExecutionTime()))
                                      .collect(Collectors.toList());

        List<LocalTime> notificationTimes = startTimes.stream()
                                        .map(startTime -> startTime.minusMinutes(15))
                                        .collect(Collectors.toList());

        botSchedule.setStartTime(startTimes);
        botSchedule.setEndTime(endTimes);
        botSchedule.setNotificationTime(notificationTimes);


        botSchedule.setRepeatOption(botScheduleDto.getRepeatOption());
        botSchedule.setDaysOfWeek(botScheduleDto.getDaysOfWeek());
        botSchedule.setMonthlyDays(botScheduleDto.getMonthlyDays());

        botSchedule.setActive(botScheduleDto.isActive());

        botSchedule.setProcess(process);
        botSchedule.setUser(user);


        return botScheduleRepository.save(botSchedule);
     }
}
