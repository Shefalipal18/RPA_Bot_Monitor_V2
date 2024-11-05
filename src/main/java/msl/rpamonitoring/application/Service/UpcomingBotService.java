package msl.rpamonitoring.application.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import msl.rpamonitoring.application.Dto.BotDto;
import msl.rpamonitoring.application.Entity.BotSchedule;
import msl.rpamonitoring.application.Enum.DaysOfWeek;
import msl.rpamonitoring.application.Repository.BotScheduleRepository;

@Service
public class UpcomingBotService {

    @Autowired
    private BotScheduleRepository botScheduleRepository;

    @Transactional
    public List<BotDto> getUpcomingBots(){
        List<BotDto> upcomingBots = new ArrayList<>();
        
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime endWindow = now.plusHours(48);
        
        List<BotSchedule> activeSchedules = botScheduleRepository.findAllActive();

        for(BotSchedule schedule : activeSchedules){
            addUpcomingBot(schedule, now, endWindow, upcomingBots);
        }

        return upcomingBots;
    }

    private void addUpcomingBot(BotSchedule schedule, LocalDateTime now, LocalDateTime endWindow, List<BotDto> upcomingBots) {
        switch (schedule.getRepeatOption()) {
            case DAILY:
                addDailyBots(schedule, now, endWindow, upcomingBots);
                break;
            case WEEKLY:
                addWeeklyBots(schedule, now, endWindow, upcomingBots);
                break;
            case WORKING_DAYS:
                addWorkingDaysBots(schedule, now, endWindow, upcomingBots);
                break;
            case NON_WORKING_DAYS:
                addNonWorkingDaysBots(schedule, now, endWindow, upcomingBots);
                break;
            case MONTHLY:
                addMonthlyBots(schedule, now, endWindow, upcomingBots);
                break;
        }
    }

    private void addDailyBots(BotSchedule schedule, LocalDateTime now, LocalDateTime endWindow, List<BotDto> upcomingBots) {
        LocalDateTime current = now;
        while (current.isBefore(endWindow)) {
            createScheduledBotDtos(schedule, current, now, endWindow, upcomingBots);
            current = current.plusDays(1);
        }
    }

    private void addWeeklyBots(BotSchedule schedule, LocalDateTime now, LocalDateTime endWindow, List<BotDto> upcomingBots) {
        LocalDateTime current = now;
        while (current.isBefore(endWindow)) {
            DaysOfWeek currentDayOfWeek = DaysOfWeek.valueOf(current.getDayOfWeek().name());
            if (schedule.getDaysOfWeek().contains(currentDayOfWeek)) {
                createScheduledBotDtos(schedule, current, now, endWindow, upcomingBots);
            }
            current = current.plusDays(1);
        }
    }

    private void addWorkingDaysBots(BotSchedule schedule, LocalDateTime now, LocalDateTime endWindow, List<BotDto> upcomingBots) {
        LocalDateTime current = now;
        while (current.isBefore(endWindow)) {
            DaysOfWeek currentDayOfWeek = DaysOfWeek.valueOf(current.getDayOfWeek().name());
            if (isWorkingDay(currentDayOfWeek)) {
                createScheduledBotDtos(schedule, current, now, endWindow, upcomingBots);
            }
            current = current.plusDays(1);
        }
    }

    private void addNonWorkingDaysBots(BotSchedule schedule, LocalDateTime now, LocalDateTime endWindow, List<BotDto> upcomingBots) {
        LocalDateTime current = now;
        while (current.isBefore(endWindow)) {
            DaysOfWeek currentDayOfWeek = DaysOfWeek.valueOf(current.getDayOfWeek().name());
            if (!isWorkingDay(currentDayOfWeek)) {
                createScheduledBotDtos(schedule, current, now, endWindow, upcomingBots);
            }
            current = current.plusDays(1);
        }
    }

    private void addMonthlyBots(BotSchedule schedule, LocalDateTime now, LocalDateTime endWindow, List<BotDto> upcomingBots) {
        LocalDateTime current = now;
        while (current.isBefore(endWindow)) {
            int currentDayOfMonth = current.getDayOfMonth();
            if (schedule.getMonthlyDays().contains(currentDayOfMonth)) {
                createScheduledBotDtos(schedule, current, now, endWindow, upcomingBots);
            }
            current = current.plusDays(1);
        }
    }

    private void createScheduledBotDtos(BotSchedule schedule, LocalDateTime currentDate, LocalDateTime now, LocalDateTime endWindow, List<BotDto> upcomingBots) {
        // Iterate by index to maintain mapping of start, end, and notification times
        List<LocalTime> startTimes = schedule.getStartTime();
        List<LocalTime> endTimes = schedule.getEndTime();
        int count = Math.min(startTimes.size(), endTimes.size());  // Assumes notification times, if any, match start times

        for (int i = 0; i < count; i++) {
            LocalTime startTime = startTimes.get(i);
            LocalTime endTime = endTimes.get(i);

            LocalDateTime botStartDateTime = LocalDateTime.of(currentDate.toLocalDate(), startTime);
            LocalDateTime botEndDateTime = LocalDateTime.of(currentDate.toLocalDate(), endTime);
            
            if (botStartDateTime.isAfter(now) && botStartDateTime.isBefore(endWindow) && botEndDateTime.isAfter(botStartDateTime)) {
                BotDto dto = new BotDto();
                dto.setProcessId(schedule.getProcess().getId());
                dto.setProcessName(schedule.getProcess().getProcessName());
                dto.setStartTime(startTime);
                dto.setNotificationTime(startTime.minusMinutes(15));
                dto.setEndTime(endTime);
                dto.setDate(currentDate.toLocalDate());
                upcomingBots.add(dto);
            }
        }
    }

    private boolean isWorkingDay(DaysOfWeek day) {
        return day != DaysOfWeek.SATURDAY && day != DaysOfWeek.SUNDAY;
    }
}
