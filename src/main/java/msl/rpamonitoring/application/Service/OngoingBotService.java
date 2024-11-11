package msl.rpamonitoring.application.Service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import msl.rpamonitoring.application.Dto.BotDto;
import msl.rpamonitoring.application.Entity.BotSchedule;
import msl.rpamonitoring.application.Enum.DaysOfWeek;
import msl.rpamonitoring.application.Repository.BotScheduleRepository;

@Service
public class OngoingBotService {
    
    @Autowired
    BotScheduleRepository botScheduleRepository;

    public List<BotDto> getOngoingBots(){
        LocalDateTime now = LocalDateTime.now();
        DayOfWeek currentDayOfWeek = now.getDayOfWeek();
        int currentDayOfMonth = now.getDayOfMonth();
        LocalTime currentTime = now.toLocalTime();

        List<BotSchedule> activeSchedules = botScheduleRepository.findAllActive();
        List<BotDto> ongoingBots = new ArrayList<>();


        for (BotSchedule schedule : activeSchedules) {
            if (isOngoing(schedule, currentDayOfWeek, currentDayOfMonth, currentTime)) {
                for (LocalTime startTime : schedule.getStartTime()) {
                    LocalTime endTime = schedule.getEndTime().get(schedule.getStartTime().indexOf(startTime));
                    // System.out.println("Start Time: " + startTime + ", End Time: " + endTime + ", Current Time: " + currentTime);

                    boolean isOngoing = false;
                    if (startTime.isBefore(endTime)) {
                        // Normal case: start time and end time are on the same day
                        isOngoing = startTime.compareTo(currentTime) <= 0 && endTime.compareTo(currentTime) >= 0;
                    } else {
                        // Special case: end time is on the next day
                        isOngoing = startTime.compareTo(currentTime) <= 0 || endTime.compareTo(currentTime) >= 0;
                    }

                    if (isOngoing) {
                        BotDto ongoingBot = new BotDto();
                        ongoingBot.setProcessId(schedule.getProcess().getId());
                        ongoingBot.setProcessName(schedule.getProcess().getProcessName());
                        ongoingBot.setStartTime(startTime);
                        ongoingBot.setNotificationTime(startTime.minusMinutes(15));
                        ongoingBot.setEndTime(endTime);
                        ongoingBot.setDate(now.toLocalDate());
                        ongoingBots.add(ongoingBot);
                    }
                }
            }
        }
        System.out.println("Ongoing Bots: " + ongoingBots);
        return ongoingBots;
    }

    private boolean isOngoing(BotSchedule schedule, DayOfWeek currentDayOfWeek, int currentDayOfMonth, LocalTime currentTime) {
        switch (schedule.getRepeatOption()) {
            case DAILY:
                // Always true for daily schedules
                return true;

            case WEEKLY:
                // Check if the current day of the week is in the daysOfWeek list
                return schedule.getDaysOfWeek().contains(DaysOfWeek.valueOf(currentDayOfWeek.name()));

            case MONTHLY:
                // Check if today’s day of the month is in the monthlyDays list
                return schedule.getMonthlyDays().contains(currentDayOfMonth);

            case WORKING_DAYS:
                // Consider MONDAY to FRIDAY as working days
                return currentDayOfWeek != DayOfWeek.SATURDAY && currentDayOfWeek != DayOfWeek.SUNDAY;

            case NON_WORKING_DAYS:
                // Consider SATURDAY and SUNDAY as non-working days
                return currentDayOfWeek == DayOfWeek.SATURDAY || currentDayOfWeek == DayOfWeek.SUNDAY;

            default:
                return false;
        }
    }

}
